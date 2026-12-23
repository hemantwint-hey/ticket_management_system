package org.example.ticksy.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.example.ticksy.entity.User;
import jakarta.validation.constraints.NotBlank;

public record TicketCreateRequest (
    @NotBlank(message = "the ticket dec should not be blank")
    @Size(max = 500, message = "title must not  exceed 500 charcter")
    String title,
    @NotBlank(message = "Description is rquired")
    String description,
    Integer departmentId,
    Integer teamId,
    Integer assignedTo,
    Integer categoryId
){}
