package org.example.ticksy.entity;

import org.example.ticksy.enums.RoutingStage;
import org.example.ticksy.enums.TicketPriority;
import org.example.ticksy.enums.TicketStatusName;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tickets")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 500)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private List<String> attachments = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private User createdBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_to")
    private User assignedTo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "closed_by")
    private User closedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id")
    private Team team;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private TicketStatusName status = TicketStatusName.OPEN;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TicketPriority priority = TicketPriority.LOW;

    @Enumerated(EnumType.STRING)
    @Column(name = "routing_stage", nullable = false, length = 30)
    private RoutingStage routingStage = RoutingStage.INITIAL_STAGE;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_email_account_id")
    private SupportEmailAccount sourceEmailAccount;

    @Column(name = "sender_email", length = 255)
    private String senderEmail;

    @Column(name = "sender_name", length = 255)
    private String senderName;

    @Column(name = "email_message_id", length = 512)
    private String emailMessageId;

    @Column(name = "email_conversation_id", length = 512)
    private String emailConversationId;

    @Column(name = "email_references", columnDefinition = "TEXT")
    private String emailReferences;

    @Column(name = "email_received_at")
    private OffsetDateTime emailReceivedAt;

    @Column(name = "is_delayed", nullable = false)
    private boolean delayed = false;

    @Column(name = "sla_breach_notified_at")
    private OffsetDateTime slaBreachNotifiedAt;

    @Column(name = "is_archived", nullable = false)
    private boolean archived = false;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    @Column(name = "closed_at")
    private OffsetDateTime closedAt;

    @Column(name = "archived_at")
    private OffsetDateTime archivedAt;
}