package vn.iotstar.util;

import java.util.Properties;
import jakarta.mail.*;
import jakarta.mail.internet.*;

public class EmailUtils {

    public static void sendMail(String to, String subject, String body) throws MessagingException {
        // Cấu hình SMTP server (ví dụ dùng Gmail)
        final String from = "phatkhang1008@gmail.com";     // Email của bạn
        final String password = "mpuw xmux emlz oxmm";    // App password (không dùng mật khẩu gmail thường)

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        // Tạo session
        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, password);
            }
        });

        // Tạo message
        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(from));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
        message.setSubject(subject);
        message.setText(body);

        // Gửi mail
        Transport.send(message);
        System.out.println("Mail sent successfully to " + to);
    }
}
