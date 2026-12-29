package org.example.ticksy.repository;

import org.example.ticksy.entity.TicketThread;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketThreadRepository extends JpaRepository<TicketThread, Integer> {

    List<TicketThread> findByTicketIdOrderByCreatedAtAsc(Integer ticketId);
}
