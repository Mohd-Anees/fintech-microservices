package com.fintech.notification_service.controller;

import com.fintech.notification_service.service.EmailService;
import com.fintech.notification_service.service.OtpService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final EmailService emailService;
    private final OtpService otpService;

    // Send general notification email
    @PostMapping("/send")
    public String sendNotification(@RequestParam String to, @RequestParam String message) {
        emailService.sendEmail(to, message);
        return "Email sent successfully!";
    }

    // Send OTP
    @PostMapping("/send-otp")
    public String sendOtp(@RequestParam String email) {
        String otp = otpService.generateAndStoreOtp(email);
        emailService.sendOtp(email, otp);
        return "OTP sent to " + email;
    }

    // Verify OTP
    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestParam String email, @RequestParam String otp) {
        boolean valid = otpService.validateOtp(email, otp);
        return valid ? "OTP verified successfully!" : "Invalid or expired OTP!";
    }
}

