package com.fintech.notification_service.dto;

import lombok.Data;

@Data
public class NotificationRequest {
    private String email;
    private String phoneNumber;
    private String message;
}