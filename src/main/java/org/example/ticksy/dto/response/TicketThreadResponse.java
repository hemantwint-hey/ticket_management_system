package org.example.ticksy.dto.response;

import org.example.ticksy.entity.TicketThread;

import java.time.OffsetDateTime;
import java.util.List;

public record TicketThreadResponse(
        Integer id,
        Integer ticketId,
        Integer userId,
        String userName,
        String message,
        List<String> attachments,
        boolean system,
        OffsetDateTime createdAt
) {
    public static TicketThreadResponse from(TicketThread thread) {
        return new TicketThreadResponse(
                thread.getId(),
                thread.getTicket().getId(),
                thread.getUser() != null ? thread.getUser().getId() : null,
                thread.getUser() != null ? thread.getUser().getName() : null,
                thread.getMessage(),
                thread.getAttachments(),
                thread.isSystem(),
                thread.getCreatedAt()
        );
    }
}