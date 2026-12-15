package com.example.notification;

import java.util.Locale;
import java.util.Objects;

/** Yüksek seviyeli sınıf: somut kanalı değil, soyutlamayı bilir (constructor injection). */
public class OrderProcessor {

    private final NotificationChannel channel;

    public OrderProcessor(NotificationChannel channel) {
        this.channel = Objects.requireNonNull(channel, "channel null olamaz");
    }

    public void completeOrder(Order order, String recipient) {
        // ... (ödeme, stok vb. iş mantığı burada olurdu)
        String message = buildMessage(order);
        channel.send(recipient, message);
    }

    String buildMessage(Order order) {
        return String.format(Locale.US, "Merhaba %s, #%s numarali siparisiniz onaylandi. Toplam: %.2f TL",
                order.customerName(), order.orderId(), order.total());
    }
}
