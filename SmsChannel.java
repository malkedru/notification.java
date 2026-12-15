package com.example.notification;

/**
 * SMS kanalı (simülasyon): konsola biçimlendirilmiş çıktı yazar.
 * Gerçek SMS için burada Twilio vb. bir sağlayıcı API'si çağrılırdı.
 */
public class SmsChannel implements NotificationChannel {
    @Override
    public void send(String recipient, String message) {
        System.out.println("[SMS] To: " + recipient + " | " + message);
    }
}
