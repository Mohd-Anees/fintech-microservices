package com.fintech.transaction_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditEvent {

    private String username;
    private String action;
    private String service;
    private String status;
    private String details;
    private String ipAddress;
}
