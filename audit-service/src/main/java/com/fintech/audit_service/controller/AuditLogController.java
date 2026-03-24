package com.fintech.audit_service.controller;
import com.fintech.audit_service.entity.AuditLog;
import com.fintech.audit_service.service.AuditLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/audit")
@RequiredArgsConstructor
public class AuditLogController {

    private final AuditLogService auditLogService;

    @GetMapping("/all")
    public List<AuditLog> getAllLogs() {
        return auditLogService.getAllLogs();
    }

    @GetMapping("/user/{username}")
    public List<AuditLog> getLogsByUsername(@PathVariable String username) {
        return auditLogService.getLogsByUsername(username);
    }

    @GetMapping("/service/{service}")
    public List<AuditLog> getLogsByService(@PathVariable String service) {
        return auditLogService.getLogsByService(service);
    }

    @GetMapping("/action/{action}")
    public List<AuditLog> getLogsByAction(@PathVariable String action) {
        return auditLogService.getLogsByAction(action);
    }

    @GetMapping("/status/{status}")
    public List<AuditLog> getLogsByStatus(@PathVariable String status) {
        return auditLogService.getLogsByStatus(status);
    }
}
