package com.example.privatesmsgatewayserver;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sms")
public class SmsController {

    private final SmsWebSocketHandler webSocketHandler;

    @Value("${sms.api-key}")
    private String apiKey;

    public SmsController(SmsWebSocketHandler webSocketHandler) {
        this.webSocketHandler = webSocketHandler;
    }
    @GetMapping("/test");
    public String test(){
        return "good";
    }
    @PostMapping("/send")
    public String sendSms(
            @RequestHeader(value = "X-API-KEY", required = false) String receivedKey,
            @RequestBody SmsRequest request) {

        // Check API key
        if (receivedKey == null || !receivedKey.equals(apiKey)) {
            return "Invalid API key";
        }

        try {

            webSocketHandler.sendSmsToPhone(
                    request.getPhone(),
                    request.getMessage()
            );

            return "SMS sent successfully";

        } catch (Exception e) {

            return "Failed: " + e.getMessage();
        }
    }
}
