package org.example.ticksy.dto.request;

import jakarta.validation.constraints.NotBlank;

public record TicketResolveRequest(
        @NotBlank(message = "Resolution note is required")
        String resolutionNote
) {}