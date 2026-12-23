package org.example.ticksy.repository;

import org.example.ticksy.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Integer> {

    List<Category> findByDepartmentIdAndActiveTrueOrderByNameAsc(Integer departmentId);
}