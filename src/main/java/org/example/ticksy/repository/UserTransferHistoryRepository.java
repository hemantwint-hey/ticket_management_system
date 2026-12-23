package org.example.ticksy.repository;

import org.example.ticksy.entity.UserTransferHistory;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserTransferHistoryRepository extends JpaRepository<UserTransferHistory, Integer> {

    @EntityGraph(attributePaths = {"user", "actor"})
    List<UserTransferHistory> findByUserIdOrderByCreatedAtDesc(Integer userId);
}