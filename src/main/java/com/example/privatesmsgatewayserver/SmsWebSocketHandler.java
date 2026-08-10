package com.example.privatesmsgatewayserver;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

@Component
public class SmsWebSocketHandler extends TextWebSocketHandler {

    private WebSocketSession phoneSession;

    @Override
    public void afterConnectionEstablished(WebSocketSession session) {

        phoneSession = session;

        System.out.println("ANDROID CONNECTED!");
    }

    @Override
    protected void handleTextMessage(
            WebSocketSession session,
            TextMessage message) {

        System.out.println(
                "Android says: " + message.getPayload()
        );
    }

    public void sendSmsToPhone(
            String phone,
            String message) throws Exception {

        if (phoneSession == null || !phoneSession.isOpen()) {

            throw new IllegalStateException(
                    "Android phone is not connected"
            );
        }

        String json = """
                {
                    "type": "SEND_SMS",
                    "phone": "%s",
                    "message": "%s"
                }
                """.formatted(phone, message);

        phoneSession.sendMessage(
                new TextMessage(json)
        );
    }
}