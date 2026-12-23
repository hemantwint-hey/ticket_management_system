package org.example.ticksy.repository;

import org.example.ticksy.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TeamRepository extends JpaRepository<Team, Integer> {

    List<Team> findByDepartmentIdAndActiveTrueOrderByNameAsc(Integer departmentId);
}