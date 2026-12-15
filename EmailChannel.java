package com.example.notification;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

/** Gmail SMTP üzerinden GERÇEK e-posta gönderir. */
public class EmailChannel implements NotificationChannel {

    private final String username;
    private final String appPassword;

    public EmailChannel(String username, String appPassword) {
        this.username = username;
        this.appPassword = appPassword;
    }

    @Override
    public void send(String recipient, String message) {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, appPassword);
            }
        });

        try {
            MimeMessage mime = new MimeMessage(session);
            mime.setFrom(new InternetAddress(username));
            mime.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipient));
            mime.setSubject("Sipariş Onayı", "UTF-8");
            mime.setText(message, "UTF-8");
            Transport.send(mime);
            System.out.println("[EMAIL] Gönderildi -> " + recipient);
        } catch (MessagingException e) {
            throw new RuntimeException("E-posta gönderilemedi: " + e.getMessage(), e);
        }
    }
}
