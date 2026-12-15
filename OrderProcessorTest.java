package com.example.notification;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class OrderProcessorTest {

    private final Order order = new Order("42", "Ayse", 100.0);

    @Test
    void sendsCorrectMessageToCorrectRecipient() {
        MockNotificationChannel mock = new MockNotificationChannel();
        OrderProcessor processor = new OrderProcessor(mock);

        processor.completeOrder(order, "ayse@example.com");

        assertEquals(1, mock.getSent().size());
        assertEquals("ayse@example.com", mock.getSent().get(0).recipient());
        assertEquals("Merhaba Ayse, #42 numarali siparisiniz onaylandi. Toplam: 100.00 TL",
                mock.getSent().get(0).message());
    }

    @Test
    void channelCanBeSwappedWithoutChangingProcessor() {
        MockNotificationChannel emailMock = new MockNotificationChannel();
        MockNotificationChannel smsMock = new MockNotificationChannel();

        new OrderProcessor(emailMock).completeOrder(order, "a@b.com");
        new OrderProcessor(smsMock).completeOrder(order, "+905550000000");

        assertEquals("a@b.com", emailMock.getSent().get(0).recipient());
        assertEquals("+905550000000", smsMock.getSent().get(0).recipient());
    }

    @Test
    void nullChannelIsRejected() {
        assertThrows(NullPointerException.class, () -> new OrderProcessor(null));
    }
}
