package org.example.ticksy.entity;

import org.example.ticksy.enums.TicketAction;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.OffsetDateTime;

@Entity
@Table(name = "ticket_activity")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class TicketActivity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ticket_id", nullable = false)
    private Ticket ticket;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private TicketAction action;

    @Column(name = "old_value", columnDefinition = "TEXT")
    private String oldValue;

    @Column(name = "new_value", columnDefinition = "TEXT")
    private String newValue;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    public static TicketActivity of(Ticket ticket, User actor, TicketAction action, String oldVal, String newVal) {
        TicketActivity act = new TicketActivity();
        act.setTicket(ticket);
        act.setUser(actor);
        act.setAction(action);
        act.setOldValue(oldVal);
        act.setNewValue(newVal);
        return act;
    }
}