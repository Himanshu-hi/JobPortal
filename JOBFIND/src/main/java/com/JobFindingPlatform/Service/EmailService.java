package com.JobFindingPlatform.Service;


import com.JobFindingPlatform.DTO.EmailRequestDTO;
import jakarta.activation.DataHandler;
import jakarta.activation.DataSource;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;
import jakarta.mail.util.ByteArrayDataSource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.Properties;

@Service
@RequiredArgsConstructor
public class EmailService {


//	@Autowired
//	private JavaMailSender mailSender;
//
//
//	public void sendEmail(EmailRequestDTO dto) {
//
//		SimpleMailMessage message = new SimpleMailMessage();
//		message.setTo(dto.getTo());
//		message.setSubject(dto.getSubject());
//		message.setText(dto.getBody());
//
//		mailSender.send(message);
//
//	}



//    public void sendEmail(EmailRequestDTO dto) {
//
//        final String fromEmail= "himanshuvishwa001@gmail.com";
//        final String password = "wkbdjauayetscekf";
//
//
//
//        Properties props = new Properties();
//
//        props.put("mail.smtp.host", "smtp.gmail.com");
//        props.put("mail.smtp.port", "587");
//        props.put("mail.smtp.auth", "true");
//        props.put("mail.smpt.starttls.enable", "true");
//
//
//
//        Session session = Session.getInstance(props, new jakarta.mail.Authenticator() {
//            protected PasswordAuthentication getPasswordAuthentication() {
//
//                return new PasswordAuthentication(fromEmail,password);
//            }
//
//        });
//
//        try {
//
//            Message message = new MimeMessage(session);
//            message.setFrom(new InternetAddress(fromEmail));
//            message.setRecipients(Message.RecipientType.TO,InternetAddress.parse(dto.getTo()) );
//            message.setSubject(dto.getSubject());
//            message.setText(dto.getBody());
//
//            MimeBodyPart mesageBodyPart = new MimeBodyPart();
//            mesageBodyPart.setText(dto.getBody());
//
//            MimeBodyPart attachmentPart = new MimeBodyPart();
//            DataSource dataSource= ByteArrayDataSource(pdfBytes,"application/pdf");
//            attachmentPart.setDataHandler(new DataHandler(dataSource));
//            attachmentPart.setFileName("invoice.pdf");
//
//            Multipart multipart=new MimeMultipart();
//            multipart.addBodyPart(mesageBodyPart);
//            multipart.addBodyPart(attachmentPart);
//
//            message.setContent(multipart);
//
//
//
//            Transport.send(message);
//            System.out.println("Email sent to"+dto.getTo());
//            System.out.println("invoice sent to"+dto.getTo());
//
//
//        } catch (MessagingException e) {
//            throw new RuntimeException("Failed to send Email" , e);
//
//        }
//    }
//}

    public void sendEmail(EmailRequestDTO dto) {

        final String fromEmail = "himanshuvishwa001@gmail.com";
        final String password = "wkbdjauayetscekf";

        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true"); // ✅ spelling correct kiya

        Session session = Session.getInstance(props, new jakarta.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(fromEmail, password);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(fromEmail));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(dto.getTo()));
            message.setSubject(dto.getSubject());

            // Body part
            MimeBodyPart messageBodyPart = new MimeBodyPart();
            messageBodyPart.setText(dto.getBody());

            // Attachment part (PDF)
            MimeBodyPart attachmentPart = new MimeBodyPart();
            DataSource dataSource = new ByteArrayDataSource(dto.getPdfBytes(), "application/pdf");
            attachmentPart.setDataHandler(new DataHandler(dataSource));
            attachmentPart.setFileName("invoice.pdf");

            // Combine
            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(messageBodyPart);
            multipart.addBodyPart(attachmentPart);

            message.setContent(multipart);

            // Send
            Transport.send(message);

            System.out.println("Email sent to " + dto.getTo());
            System.out.println("Invoice sent to " + dto.getTo());

        } catch (MessagingException e) {
            throw new RuntimeException("Failed to send Email", e);
        }
    }
}



