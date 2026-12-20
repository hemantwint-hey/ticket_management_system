package org.example.ticksy.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.OffsetDateTime;

@Entity
@Table(name = "user_transfer_history")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class UserTransferHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "actor_id")
    private User actor;

    @Column(name = "old_department_id")
    private Integer oldDepartmentId;

    @Column(name = "new_department_id")
    private Integer newDepartmentId;

    @Column(name = "old_team_id")
    private Integer oldTeamId;

    @Column(name = "new_team_id")
    private Integer newTeamId;

    @Column(name = "reassigned_ticket_count", nullable = false)
    private Integer reassignedTicketCount = 0;

    @Column(columnDefinition = "TEXT")
    private String reason;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;
}