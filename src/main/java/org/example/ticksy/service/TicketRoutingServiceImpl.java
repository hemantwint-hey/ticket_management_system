package org.example.ticksy.service;

import lombok.RequiredArgsConstructor;
import org.aspectj.weaver.loadtime.Agent;
import org.example.ticksy.dto.request.TicketAssignAgentRequest;
import org.example.ticksy.dto.request.TicketResolveRequest;
import org.example.ticksy.dto.request.TicketRouteDepartmentRequest;
import org.example.ticksy.dto.request.TicketStatusRequest;
import org.example.ticksy.dto.response.TicketResponse;
import org.example.ticksy.entity.*;
import org.example.ticksy.enums.RoleName;
import org.example.ticksy.enums.RoutingStage;
import org.example.ticksy.enums.TicketAction;
import org.example.ticksy.enums.TicketStatusName;
import org.example.ticksy.exception.ApiException;
import org.example.ticksy.repository.*;
import org.example.ticksy.service.Interfaces.TicketRoutingService;
import org.springframework.boot.actuate.autoconfigure.observation.ObservationProperties;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.AutoPopulatingList;

import java.time.OffsetDateTime;


@Service
@RequiredArgsConstructor
public class TicketRoutingServiceImpl implements TicketRoutingService {
    private final TicketRepository ticketRepository;
    private final TicketThreadRepository threadRepository;
    private final TicketActivityRepository activityRepository;
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final TeamRepository teamRepository;
    private final CategoryRepository categoryRepository;

    @Override
    @Transactional
    public TicketResponse claim(Integer ticketId, User actor) {
        if(actor.getRole() == RoleName.WATCHER){
            throw new ApiException(HttpStatus.FORBIDDEN,"you cannot claim tickets");
        }
        Ticket ticket = ticketRepository.findById(ticketId).orElseThrow(
                () -> new ApiException(HttpStatus.NOT_FOUND,"ticket  doesnt exist")
        );
        if(ticket.getAssignedTo() != null)throw new ApiException(HttpStatus.CONFLICT,"ticket is already claimed");
        ticket.setAssignedTo(actor);
        ticket.setRoutingStage(RoutingStage.ASSIGNED);
        if(ticket.getStatus() == TicketStatusName.OPEN){
            ticket.setStatus(TicketStatusName.IN_PROGRESS);
        }
        Ticket saved = ticketRepository.save(ticket);
        threadRepository.save(TicketThread.systemPost(ticket,actor,"Ticket claimed by" + actor.getName()));
        activityRepository.save(TicketActivity.of(saved, actor, TicketAction.CLAIMED,null, actor.getEmail()));
        return TicketResponse.from(saved);
    }

    @Override
    @Transactional
    public TicketResponse routeToDepartment(Integer ticketId, TicketRouteDepartmentRequest req, User actor) {
        if(actor.getRole() == RoleName.WATCHER){
            throw new ApiException(HttpStatus.FORBIDDEN,"you cannot route tickets");
        }
        Ticket ticket = ticketRepository.findById(ticketId).orElseThrow(
                () -> new ApiException(HttpStatus.NOT_FOUND,"ticket  doesnt exist")
        );
        Department departement = departmentRepository.findById(req.departmentId())
                .orElseThrow(()-> new ApiException(HttpStatus.NOT_FOUND,"departement doesnt exist"));

        String oldDepart = ticket.getDepartment() != null ? ticket.getDepartment().getName():null;
        ticket.setDepartment(departement);
        ticket.setAssignedTo(null);
        ticket.setRoutingStage(RoutingStage.DEPARTMENTAL);
        if(req.teamId() != null){
            Team team = teamRepository.findById(req.teamId()).orElseThrow(
                    ()-> new ApiException(HttpStatus.NOT_FOUND,"Team id doesnt exist"));
            if(!team.getDepartment().getId().equals(departement.getId()))
                throw new ApiException(HttpStatus.CONFLICT,"team doesnt belongs to this departement");

            ticket.setTeam(team);
        }
        else ticket.setTeam(null);
        if(req.categoryId() != null){
            Category category = categoryRepository.findById(req.categoryId()).orElseThrow(
                    () -> new ApiException(HttpStatus.NOT_FOUND,"caategory doesnt exist")
            );
            if(!category.getDepartment().getId().equals(req.departmentId()))
                throw new ApiException(HttpStatus.CONFLICT,"Conflict doesnt belong to this departement");
            ticket.setCategory(category);
        }
        else ticket.setCategory(null);
        Ticket saved = ticketRepository.save(ticket);
        threadRepository.save(TicketThread.systemPost(ticket,actor,"ticket route to departement"+departement.getName()));
        activityRepository.save(TicketActivity.of(ticket,actor,TicketAction.ROUTED_TO_DEPARTMENT,oldDepart,departement.getName()));
        return TicketResponse.from(ticket);
    }

    @Override
    @Transactional
    public TicketResponse routeToAgent(Integer ticketId, TicketAssignAgentRequest req, User actor) {
        if(actor.getRole() == RoleName.WATCHER || actor.getRole() == RoleName.AGENT){
            throw new ApiException(HttpStatus.FORBIDDEN,"you cannot route tickets");
        }
        Ticket ticket = ticketRepository.findById(ticketId).orElseThrow(
                () -> new ApiException(HttpStatus.NOT_FOUND,"ticket  doesnt exist")
        );
        User assignee = userRepository.findById(req.assigneeId()).orElseThrow(
                ()-> new ApiException(HttpStatus.NOT_FOUND,"agent doesnt exist")
        );
        if(!assignee.isActive())throw new ApiException(HttpStatus.BAD_REQUEST,"User is in active cant reassigned it to it");
        if(actor.isDepartmentManager()){
            Integer managerDeptId = actor.getDepartment().getId();
            Integer assignedDeptId = ticket.getDepartment().getId();
            if(managerDeptId == null || (managerDeptId != assignedDeptId))
                throw new ApiException(HttpStatus.FORBIDDEN,"You are not authorized to route agent");
        }
        String oldAssignee = ticket.getAssignedTo()!= null ?ticket.getAssignedTo().getName():null;
        ticket.setAssignedTo(assignee);
        threadRepository.save(TicketThread.systemPost(ticket,actor,"ticket routed to "+assignee.getName()));
        activityRepository.save(TicketActivity.of(ticket,actor,TicketAction.ROUTED_TO_AGENT,oldAssignee,assignee.getEmail()));

        return TicketResponse.from(ticket);
    }

    @Override
    @Transactional
    public TicketResponse resolveDirectly(Integer ticketId, TicketResolveRequest req, User actor) {
        if (actor.getRole() == RoleName.WATCHER) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Watchers cannot update ticket status");
        }

        Ticket ticket = ticketRepository.findByIdForUpdate(ticketId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Ticket not found"));
        TicketStatusName old = ticket.getStatus();
        ticket.setRoutingStage(RoutingStage.RESOLVED_INITIAL);
        ticket.setStatus(TicketStatusName.RESOLVED);
        ticket.setClosedBy(actor);
        ticket.setClosedAt(OffsetDateTime.now());
        Ticket saved = ticketRepository.save(ticket);
        threadRepository.save(TicketThread.systemPost(saved, actor, "Resolved directly at triage: " + req.resolutionNote()));
        activityRepository.save(TicketActivity.of(saved, actor, TicketAction.RESOLVED_DIRECTLY, oldStatus.name(), TicketStatusName.RESOLVED.name()));

        return TicketResponse.from(saved);
    }

    @Override
    @Transactional
    public TicketResponse changeStatus(Integer ticketId, TicketStatusRequest req, User actor) {
        if (actor.getRole() == RoleName.WATCHER) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Watchers cannot update ticket status");
        }

        Ticket ticket = ticketRepository.findByIdForUpdate(ticketId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Ticket not found"));
       TicketStatusName oldStatus = ticket.getStatus();
       TicketStatusName newStatus = req.status();
       if(newStatus == TicketStatusName.CLOSED || newStatus == TicketStatusName.RESOLVED){
           ticket.setClosedBy(actor);
           ticket.setClosedAt(OffsetDateTime.now());
       }
       else if(oldStatus == TicketStatusName.OPEN || oldStatus == TicketStatusName.IN_PROGRESS){
            ticket.setClosedBy(null);
            ticket.setClosedAt(null);
       }
        Ticket saved = ticketRepository.save(ticket);
        threadRepository.save(TicketThread.systemPost(saved, actor, "Status changed from " + oldStatus + " to " + newStatus));
        activityRepository.save(TicketActivity.of(saved, actor, TicketAction.STATUS_CHANGED, oldStatus.name(), newStatus.name()));

        return TicketResponse.from(saved);
    }
}
