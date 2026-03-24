package com.fintech.notification_service.service;


import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class OtpService {

    // Store OTP with expiry time
    private final Map<String, OtpData> otpStore = new HashMap<>();

    public String generateAndStoreOtp(String email) {
        String otp = com.fintech.notification_service.util.OtpUtil.generateOtp();
        otpStore.put(email, new OtpData(otp, LocalDateTime.now().plusMinutes(5)));
        return otp;
    }

    public boolean validateOtp(String email, String otp) {
        OtpData otpData = otpStore.get(email);
        if (otpData == null) return false;
        if (LocalDateTime.now().isAfter(otpData.expiry())) {
            otpStore.remove(email);
            return false;
        }
        if (otpData.otp().equals(otp)) {
            otpStore.remove(email); // OTP used, remove it
            return true;
        }
        return false;
    }

    private record OtpData(String otp, LocalDateTime expiry) {}
}
