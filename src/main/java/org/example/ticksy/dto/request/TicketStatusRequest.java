package org.example.ticksy.dto.request;

import org.example.ticksy.enums.TicketStatusName;
import jakarta.validation.constraints.NotNull;

public record TicketStatusRequest(
        @NotNull(message = "Status is required")
        TicketStatusName status
) {}