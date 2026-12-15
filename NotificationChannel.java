package com.example.notification;

/** Soyutlama: OrderProcessor sadece bu arayüzü bilir. */
public interface NotificationChannel {
    void send(String recipient, String message);
}
