package org.example.ticksy.repository;

import org.example.ticksy.entity.SystemSetting;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SystemSettingRepository extends JpaRepository<SystemSetting, Integer> {
}