package org.example.ticksy.dto.request;

import jakarta.validation.constraints.NotNull;

public record TicketAssignAgentRequest(
        @NotNull(message = "Assignee ID is required")
        Integer assigneeId
) {}