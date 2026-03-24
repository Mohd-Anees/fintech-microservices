package com.fintech.audit_service.kafka;


import com.fintech.audit_service.dto.AuditEvent;
import com.fintech.audit_service.entity.AuditLog;
import com.fintech.audit_service.repository.AuditLogRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
@Slf4j
public class AuditEventConsumer {

    private final AuditLogRepository auditLogRepository;

    @KafkaListener(topics = "audit-events", groupId = "audit-group")
    public void consume(AuditEvent event) {

        log.info("Received audit event: {} - {} - {}", event.getService(), event.getAction(), event.getUsername());

        AuditLog auditLog = AuditLog.builder()
                .username(event.getUsername())
                .action(event.getAction())
                .service(event.getService())
                .status(event.getStatus())
                .details(event.getDetails())
                .ipAddress(event.getIpAddress())
                .timestamp(LocalDateTime.now())
                .build();

        auditLogRepository.save(auditLog);
    }
}
