package com.college.learningplatform.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    @Autowired
    private JavaMailSender mailSender;

    public void sendEnrollmentNotification(String to, String courseTitle) {
        String subject = "Enrollment Successful";
        String text = "You have been enrolled in the course: " + courseTitle;
        sendEmail(to, subject, text);
    }

    public void sendQuizResultNotification(String to, String quizTitle, int score) {
        String subject = "Quiz Result";
        String text = "You scored " + score + " in quiz: " + quizTitle;
        sendEmail(to, subject, text);
    }

    public void sendVerificationEmail(String to, String token) {
        String subject = "Verify your email";
        String verificationUrl = "http://localhost:8080/api/auth/verify?token=" + token;
        String text = "Click the link to verify your email: " + verificationUrl;
        sendEmail(to, subject, text);
    }

    private void sendEmail(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        try {
            mailSender.send(message);
        } catch (IllegalArgumentException | MailException e) {
            System.err.println("Email error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error while sending email: " + e.getMessage());
        }
    }
}
