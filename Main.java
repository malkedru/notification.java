package com.example.notification;

import java.util.Scanner;

public class Main {

    private static final String DEFAULT_EMAIL = "malkedru@gmail.com";

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int orderNo = 1000;

        while (true) {
            System.out.println("\n=== Bildirim Kanalı Seç ===");
            System.out.println("1) E-posta (gerçek mail)");
            System.out.println("2) SMS (simülasyon)");
            System.out.println("0) Çıkış");
            System.out.print("Seçim: ");
            String choice = in.nextLine().trim();

            NotificationChannel channel;
            String recipient;

            switch (choice) {
                case "1" -> {
                    String user = System.getenv("GMAIL_USER");
                    String pass = System.getenv("GMAIL_APP_PASSWORD");
                    if (user == null || pass == null) {
                        System.out.println("HATA: GMAIL_USER ve GMAIL_APP_PASSWORD ortam değişkenlerini ayarla.");
                        continue;
                    }
                    channel = new EmailChannel(user, pass);
                    System.out.print("Alıcı e-posta [" + DEFAULT_EMAIL + "]: ");
                    String r = in.nextLine().trim();
                    recipient = r.isEmpty() ? DEFAULT_EMAIL : r;
                }
                case "2" -> {
                    channel = new SmsChannel();
                    System.out.print("Telefon numarası [+905551112233]: ");
                    String r = in.nextLine().trim();
                    recipient = r.isEmpty() ? "+905551112233" : r;
                }
                case "0" -> { return; }
                default -> { System.out.println("Geçersiz seçim."); continue; }
            }

            // Kanal çalışma zamanında değişiyor; OrderProcessor aynı kalıyor.
            OrderProcessor processor = new OrderProcessor(channel);
            try {
                processor.completeOrder(new Order(String.valueOf(++orderNo), "Kedru", 149.90), recipient);
            } catch (RuntimeException e) {
                System.out.println("Bildirim hatası: " + e.getMessage());
            }
        }
    }
}
