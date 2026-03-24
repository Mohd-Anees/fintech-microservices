package com.fintech.transaction_service.kafka;

import com.fintech.transaction_service.dto.AuditEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class AuditEventProducer {

    private final KafkaTemplate<String, AuditEvent> kafkaTemplate;

    public void sendAuditEvent(AuditEvent event) {
        log.info("Sending audit event: {} - {}", event.getAction(), event.getUsername());
        kafkaTemplate.send("audit-events", event);
    }
}
