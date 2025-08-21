package com.college.learningplatform.service;

import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

@SpringBootTest(classes = com.Learning.LearningPlatformApplication.class)
public class EmailServiceTest {

    @Mock
    private JavaMailSender mailSender;

    @InjectMocks
    private EmailService emailService;

    @Test
    public void testSendVerificationEmail() {
        // Arrange
        String to = "test@example.com";
        String token = "123456";
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Verify your email");
        message.setText("Click the link to verify your email: http://localhost:8080/api/auth/verify?token=" + token);

        // Act
        emailService.sendVerificationEmail(to, token);

        // Assert
        verify(mailSender, times(1)).send(any(SimpleMailMessage.class));
    }
}
