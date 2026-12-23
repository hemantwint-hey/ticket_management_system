package org.example.ticksy.repository;

import org.example.ticksy.entity.TicketActivity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketActivityRepository extends JpaRepository<TicketActivity, Integer> {

    @EntityGraph(attributePaths = {"user"})
    List<TicketActivity> findByTicketIdOrderByCreatedAtDesc(Integer ticketId);
}