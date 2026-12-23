package org.example.ticksy.repository;

import org.example.ticksy.entity.SupportEmailAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SupportEmailAccountRepository extends JpaRepository<SupportEmailAccount, Integer> {

    List<SupportEmailAccount> findByActiveTrue();
}