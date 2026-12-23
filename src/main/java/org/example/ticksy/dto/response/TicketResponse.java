package org.example.ticksy.dto.response;

import org.example.ticksy.entity.Ticket;
import org.example.ticksy.enums.RoutingStage;
import org.example.ticksy.enums.TicketPriority;
import org.example.ticksy.enums.TicketStatusName;

import java.time.OffsetDateTime;
import java.util.List;

public record TicketResponse(
        Integer id,
        String title,
        String description,
        List<String> attachments,
        TicketStatusName status,
        TicketPriority priority,
        RoutingStage routingStage,
        Integer createdById,
        String createdByName,
        Integer assignedToId,
        String assignedToName,
        Integer departmentId,
        String departmentName,
        Integer teamId,
        String teamName,
        Integer categoryId,
        String categoryName,
        String senderEmail,
        boolean delayed,
        boolean archived,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt,
        OffsetDateTime closedAt
) {
    public static TicketResponse from(Ticket t) {
        return new TicketResponse(
                t.getId(),
                t.getTitle(),
                t.getDescription(),
                t.getAttachments(),
                t.getStatus(),
                t.getPriority(),
                t.getRoutingStage(),
                t.getCreatedBy() != null ? t.getCreatedBy().getId() : null,
                t.getCreatedBy() != null ? t.getCreatedBy().getName() : null,
                t.getAssignedTo() != null ? t.getAssignedTo().getId() : null,
                t.getAssignedTo() != null ? t.getAssignedTo().getName() : null,
                t.getDepartment() != null ? t.getDepartment().getId() : null,
                t.getDepartment() != null ? t.getDepartment().getName() : null,
                t.getTeam() != null ? t.getTeam().getId() : null,
                t.getTeam() != null ? t.getTeam().getName() : null,
                t.getCategory() != null ? t.getCategory().getId() : null,
                t.getCategory() != null ? t.getCategory().getName() : null,
                t.getSenderEmail(),
                t.isDelayed(),
                t.isArchived(),
                t.getCreatedAt(),
                t.getUpdatedAt(),
                t.getClosedAt()
        );
    }
}