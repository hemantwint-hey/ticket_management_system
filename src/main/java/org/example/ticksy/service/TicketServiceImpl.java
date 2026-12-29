package org.example.ticksy.service;
import org.example.ticksy.dto.request.TicketCreateRequest;
import org.example.ticksy.dto.response.TicketResponse;
import org.example.ticksy.dto.response.TicketThreadResponse;
import org.example.ticksy.entity.*;
import org.example.ticksy.enums.*;
import org.example.ticksy.exception.ApiException;
import org.example.ticksy.repository.*;
import lombok.RequiredArgsConstructor;
import org.example.ticksy.repository.TicketRepository;
import org.example.ticksy.service.Interfaces.TicketService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {
    private final TicketRepository ticketRepository;
    private final TicketThreadRepository threadRepository;
    private final TicketActivityRepository activityRepository;
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final TeamRepository teamRepository;
    private final CategoryRepository categoryRepository;
    private final StorageService storageService;


    @Override
    @Transactional
    public TicketResponse createFromWeb(TicketCreateRequest request, List<MultipartFile> files, User creator) {
        if(creator.getRole() == RoleName.WATCHER){
            throw new ApiException(HttpStatus.FORBIDDEN,"Watchers have read only access ");
        }
        Ticket ticket = new Ticket();
        ticket.setTitle(request.title());
        ticket.setPriority(TicketPriority.LOW);
        ticket.setCreatedBy(creator);
        ticket.setDescription(request.description());
        ticket.setStatus(TicketStatusName.OPEN);
        Department dept = null;
        if(request.departmentId() != null){
             dept = departmentRepository.findById(request.departmentId())
                    .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND,"department not found"));
            ticket.setDepartment(dept);
            ticket.setRoutingStage(RoutingStage.DEPARTMENTAL);
        }
        else{
            ticket.setRoutingStage(RoutingStage.INITIAL_STAGE);
        }
        if(request.teamId() != null){
            Team team = teamRepository.findById(request.teamId())
                    .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND,"team not found"));
            ticket.setTeam(team);
            if (dept == null) {
                dept = team.getDepartment();
                ticket.setDepartment(dept);
                ticket.setRoutingStage(RoutingStage.DEPARTMENTAL);
            }
        }
        if(request.categoryId() !=  null){
            Category category = categoryRepository.findById(request.categoryId())
                    .orElseThrow(()-> new ApiException(HttpStatus.NOT_FOUND,"Category not found"));
            ticket.setCategory(category);
            if (dept == null) {
                dept = category.getDepartment();
                ticket.setDepartment(dept);
                ticket.setRoutingStage(RoutingStage.DEPARTMENTAL);
            }
        }
        if(request.assignedTo() != null){
            if(creator.getRole() == RoleName.AGENT){
                throw new ApiException(HttpStatus.FORBIDDEN,"Agents cannot reassign the tickets");
            }
            User assignee = userRepository.findById(request.assignedTo())
                    .orElseThrow(()-> new ApiException(HttpStatus.NOT_FOUND,"Agent not found"));
            if (!assignee.isActive()) {
                throw new ApiException(HttpStatus.BAD_REQUEST, "Cannot assign ticket to an inactive user");
            }
            if(creator.isDepartmentManager()){
                Integer managerDeptId = creator.getDepartment() != null ? creator.getDepartment().getId(): null;
                Integer assigneeId = assignee.getDepartment() != null ? assignee.getDepartment().getId() :  null;
                if(managerDeptId == null || !managerDeptId.equals(assigneeId)){
                    throw new ApiException(HttpStatus.FORBIDDEN,"You are not authorized to reassign the id");
                }
            }
            if (dept != null && assignee.getDepartment() != null
                    && !assignee.getDepartment().getId().equals(dept.getId())) {
                throw new ApiException(HttpStatus.BAD_REQUEST, "Assigned agent does not belong to the selected department");
            }

            if (dept == null && assignee.getDepartment() != null) {
                ticket.setDepartment(assignee.getDepartment());
            }

            ticket.setAssignedTo(assignee);
            ticket.setRoutingStage(RoutingStage.ASSIGNED);
        }
        Ticket saved = ticketRepository.save(ticket);
        if (files != null && !files.isEmpty()) {
            List<String> urls = storageService.uploadAttachments(saved.getId(), "new", files);
            saved.setAttachments(urls);
            saved = ticketRepository.save(saved);
        }
        activityRepository.save(TicketActivity.of(saved,creator, TicketAction.TICKET_CREATED,null,saved.getRoutingStage().name()));
        return TicketResponse.from(ticket);
    }

    @Override
    @Transactional(readOnly = true)
    public TicketResponse getTicketDetails(Integer ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND,"ticket doesnt exist"));
        return TicketResponse.from(ticket);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TicketResponse> listVisibleTickets(User currentUser, Pageable pageable) {
        return ticketRepository.findAll(TicketSpecification.visibleTo(currentUser),pageable).map(TicketResponse::from);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TicketThreadResponse> getThreads(Integer ticketId) {
        return threadRepository.findByTicketIdOrderByCreatedAtAsc(ticketId)
                .stream()
                .map(TicketThreadResponse::from)
                .toList();
    }

    @Override
    @Transactional
    public TicketThreadResponse addReply(Integer ticketId, String message, User author, List<MultipartFile> files) {
        if(author.getRole() == RoleName.WATCHER){
            throw new ApiException(HttpStatus.FORBIDDEN,"you can add reply you can only see the tickets");
        }
        Ticket ticket = ticketRepository.findById(ticketId).orElseThrow(()->new ApiException(HttpStatus.NOT_FOUND,"ticket not found"));
        TicketThread thread = new TicketThread();
        thread.setTicket(ticket);
        thread.setUser(author);
        thread.setMessage(message);
        thread.setSystem(false);

        if (files != null && !files.isEmpty()) {
            List<String> urls = storageService.uploadAttachments(ticketId, "thread", files);
            thread.setAttachments(urls);
        }

        TicketThread saved = threadRepository.save(thread);
        return TicketThreadResponse.from(saved);
    }

}
