package org.example.ticksy.repository;

import org.example.ticksy.entity.Ticket;
import org.example.ticksy.enums.TicketStatusName;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

public interface TicketRepository extends JpaRepository<Ticket, Integer>, JpaSpecificationExecutor<Ticket> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT t FROM Ticket t WHERE t.id = :id")
    Optional<Ticket> findByIdForUpdate(@Param("id") Integer id);

    @EntityGraph(attributePaths = {"createdBy", "assignedTo", "closedBy", "department", "team", "category"})
    Optional<Ticket> findWithDetailsById(Integer id);

    @Override
    @EntityGraph(attributePaths = {"createdBy", "assignedTo", "department", "team", "category"})
    Page<Ticket> findAll(Specification<Ticket> spec, Pageable pageable);

    Optional<Ticket> findFirstByEmailConversationIdOrderByCreatedAtDesc(String emailConversationId);

    Optional<Ticket> findFirstByEmailMessageId(String emailMessageId);

    @EntityGraph(attributePaths = {"department", "category"})
    @Query("SELECT t FROM Ticket t WHERE t.archived = false AND t.status IN :statuses")
    List<Ticket> findAllActiveForSlaEvaluation(@Param("statuses") List<TicketStatusName> statuses);

    @Modifying
    @Query("""
        UPDATE Ticket t
        SET t.archived = true, t.archivedAt = :now
        WHERE t.archived = false
          AND t.status IN :statuses
          AND COALESCE(t.closedAt, t.updatedAt) < :cutoff
    """)
    int archiveResolvedBefore(
            @Param("statuses") List<TicketStatusName> statuses,
            @Param("cutoff") OffsetDateTime cutoff,
            @Param("now") OffsetDateTime now
    );
}