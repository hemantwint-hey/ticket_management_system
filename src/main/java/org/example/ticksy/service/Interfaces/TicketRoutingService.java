package org.example.ticksy.service.Interfaces;

import org.example.ticksy.dto.request.TicketAssignAgentRequest;
import org.example.ticksy.dto.request.TicketResolveRequest;
import org.example.ticksy.dto.request.TicketRouteDepartmentRequest;
import org.example.ticksy.dto.request.TicketStatusRequest;
import org.example.ticksy.dto.response.TicketResponse;
import org.example.ticksy.entity.User;

public interface TicketRoutingService {
    TicketResponse claim(Integer ticketId, User actor);

    TicketResponse routeToDepartment(Integer ticketId, TicketRouteDepartmentRequest req, User actor);

    TicketResponse routeToAgent(Integer ticketId, TicketAssignAgentRequest req, User actor);

    TicketResponse resolveDirectly(Integer ticketId, TicketResolveRequest req, User actor);

    TicketResponse changeStatus(Integer ticketId, TicketStatusRequest req, User actor);
}
