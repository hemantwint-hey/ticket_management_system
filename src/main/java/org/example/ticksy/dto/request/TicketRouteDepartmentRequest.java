package org.example.ticksy.dto.request;

import jakarta.validation.constraints.NotNull;

public record TicketRouteDepartmentRequest(
        @NotNull(message = "Department ID is required")
        Integer departmentId,
        Integer teamId,
        Integer categoryId
) {}