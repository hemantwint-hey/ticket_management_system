package org.example.ticksy.service;

import org.example.ticksy.entity.Ticket;
import org.example.ticksy.entity.User;
import org.springframework.data.jpa.domain.Specification;

public class TicketSpecification {
    public static Specification<Ticket> visibleTo(User currentUser) {
        return null;
    }
}
