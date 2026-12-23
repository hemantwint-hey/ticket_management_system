package org.example.ticksy.service;

import lombok.RequiredArgsConstructor;
import org.example.ticksy.repository.TicketRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final TicketRepository ticketRepository;

}
