package com.fintech.audit_service.repository;


import com.fintech.audit_service.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

    List<AuditLog> findByUsername(String username);
    List<AuditLog> findByService(String service);
    List<AuditLog> findByAction(String action);
    List<AuditLog> findByStatus(String status);
}
