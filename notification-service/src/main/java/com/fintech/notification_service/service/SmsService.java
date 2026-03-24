package com.fintech.notification_service.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.HashMap;
import java.util.Map;

@Service
public class SmsService {

    @Value("${fast2sms.api-key}")
    private String apiKey;

    private final WebClient webClient = WebClient.create("https://www.fast2sms.com");

    public void sendSms(String phoneNumber, String message) {
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("route", "v3");          // ✅ use v3 route for custom message
        requestBody.put("sender_id", "TXTIND");
        requestBody.put("message", message);
        requestBody.put("language", "english");
        requestBody.put("flash", 0);
        requestBody.put("numbers", phoneNumber);

        String response = webClient.post()
                .uri("/dev/bulkV2")
                .header("authorization", apiKey)
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .header(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .bodyValue(requestBody)
                .retrieve()
                .onStatus(
                        status -> status.is4xxClientError() || status.is5xxServerError(),
                        clientResponse -> clientResponse.bodyToMono(String.class)
                                .map(body -> {
                                    System.out.println("Fast2SMS Error Body: " + body); // ✅ print exact error
                                    return new RuntimeException("Fast2SMS error: " + body);
                                })
                )
                .bodyToMono(String.class)
                .block();

        System.out.println("Fast2SMS Response: " + response);
    }
}