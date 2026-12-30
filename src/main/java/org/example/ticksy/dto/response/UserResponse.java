package org.example.ticksy.dto.response;

import org.example.ticksy.entity.User;
import org.example.ticksy.enums.RoleName;

public record UserResponse(
        Integer id,
        String name,
        String email,
        RoleName role,
        Integer departmentId,
        String departmentName,
        boolean active
) {
    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole(),
                user.getDepartment() != null ? user.getDepartment().getId() : null,
                user.getDepartment() != null ? user.getDepartment().getName() : null,
                user.isActive()
        );
    }
}