package org.example.ticksy.repository;

import org.example.ticksy.entity.User;
import org.example.ticksy.enums.RoleName;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    @EntityGraph(attributePaths = {"department", "team"})
    Optional<User> findByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCase(String email);

    @EntityGraph(attributePaths = {"department"})
    List<User> findByActiveTrueAndInitialAgentTrue();

    @EntityGraph(attributePaths = {"department"})
    List<User> findByDepartmentIdAndActiveTrue(Integer departmentId);

    @EntityGraph(attributePaths = {"department"})
    List<User> findByDepartmentIdAndRoleAndActiveTrue(Integer departmentId, RoleName role);
}