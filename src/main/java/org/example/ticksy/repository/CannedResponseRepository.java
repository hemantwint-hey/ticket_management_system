package org.example.ticksy.repository;

import org.example.ticksy.entity.CannedResponse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CannedResponseRepository extends JpaRepository<CannedResponse, Integer> {

    List<CannedResponse> findByDepartmentIdOrDepartmentIsNullOrderByTitleAsc(Integer departmentId);
}