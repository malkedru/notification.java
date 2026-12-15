package com.example.notification;

import java.util.ArrayList;
import java.util.List;

/** Sahte kanal: gerçek I/O yapmaz, gönderilenleri hafızada tutar. */
public class MockNotificationChannel implements NotificationChannel {

    public record Sent(String recipient, String message) { }

    private final List<Sent> sent = new ArrayList<>();

    @Override
    public void send(String recipient, String message) {
        sent.add(new Sent(recipient, message));
    }

    public List<Sent> getSent() {
        return sent;
    }
}
