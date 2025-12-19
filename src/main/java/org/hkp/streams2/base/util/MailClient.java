package org.hkp.streams2.base.util;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

@Component
public class MailClient {

    private static final Logger logger = LoggerFactory.getLogger(MailClient.class);

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String from;

    @Value("${spring.mail.username.errorHandling}")
    private String fromErrorHandling;

    @Value("${deploy.environment}")
    private String environment;

//    public void sendMail(String[] to,String subject, String content){
//        try {
//            if ("DEV".equalsIgnoreCase(environment)) subject = "[DEV]" + " " + subject;
//            if ("UAT".equalsIgnoreCase(environment)) subject = "[UAT]" + " " + subject;
//
//            MimeMessage message = mailSender.createMimeMessage();
//            MimeMessageHelper helper = new MimeMessageHelper(message);
////            helper.setFrom("German Community <communityproject12@163.com>"); // if want to add alias, you can use this.
//            helper.setFrom(from);
//            helper.setTo(to);
////            helper.setCc(cc);
//            helper.setSubject(subject);
//            helper.setText(content, true);
//            mailSender.send(helper.getMimeMessage());
//        } catch (MessagingException e) {
//            e.printStackTrace();
//            logger.error("send email error" + e.getMessage());
//        }
//    }

    public void sendMail(String[] to,String[] cc, String subject, String content) throws MessagingException {
        if ("DEV".equalsIgnoreCase(environment)) subject = "[DEV]" + " " + subject;
        if ("UAT".equalsIgnoreCase(environment)) subject = "[UAT]" + " " + subject;

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message);
//            helper.setFrom("German Community <communityproject12@163.com>"); // if want to add alias, you can use this.
        helper.setFrom(from);
        helper.setTo(to);
        if (cc != null) {
            helper.setCc(cc);
        }
        helper.setSubject(subject);
        helper.setText(content, true);
        mailSender.send(helper.getMimeMessage());
    }

//    public void sendMail(String to,String subject, String content, Boolean isErrorHandling){
//        if (!isErrorHandling) return;
//        try {
//            if ("DEV".equalsIgnoreCase(environment)) subject = "[DEV]" + " " + subject;
//            if ("UAT".equalsIgnoreCase(environment)) subject = "[UAT]" + " " + subject;
//
//            MimeMessage message = mailSender.createMimeMessage();
//            MimeMessageHelper helper = new MimeMessageHelper(message);
//            helper.setFrom(fromErrorHandling);
//            helper.setTo(to);
//            helper.setSubject(subject);
//            helper.setText(content, true);
//            mailSender.send(helper.getMimeMessage());
//        } catch (MessagingException e) {
//            e.printStackTrace();
//            logger.error("send email error" + e.getMessage());
//        }
//    }
}