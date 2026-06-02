package com.re.hackathong.ss8service.repository;

import com.re.hackathong.ss8service.entity.ErrorLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ErrorLogRepository
        extends JpaRepository<ErrorLog, Long> {
}