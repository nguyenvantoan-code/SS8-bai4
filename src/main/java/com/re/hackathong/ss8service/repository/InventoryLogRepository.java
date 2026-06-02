package com.re.hackathong.ss8service.repository;

import com.re.hackathong.ss8service.entity.InventoryLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryLogRepository
        extends JpaRepository<InventoryLog, Long> {
}