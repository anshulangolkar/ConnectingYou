package com.example.connectingyou.service.common.impl;

import com.example.connectingyou.exception.EmailSendingFailureException;
import com.example.connectingyou.exception.ExceptionMessages;
import com.example.connectingyou.service.common.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender javaMailSender;

    @Value("${spring.mail.username}")
    private String sender;

    @Override
    public String employeeOnboardInvitation(String emailId){

        String uniqueKey = null;

        String invitationMessage = """
                We Invite you to register for the company,
                find the below registration key.
                Please click on the link and register before the invitation expires.
                Unique Key:
                """;

        try {

            SimpleMailMessage mailMessage = new SimpleMailMessage();

            uniqueKey = UUID.randomUUID().toString();

            mailMessage.setFrom(sender);
            mailMessage.setTo(emailId);
            mailMessage.setSubject("Invitation for Employee On-Board");
            mailMessage.setText(invitationMessage+" "+uniqueKey);

            javaMailSender.send(mailMessage);

        }catch (EmailSendingFailureException ex){
            throw new EmailSendingFailureException(ExceptionMessages.EMAIL_SENDING_FAILURE);
        }

        return uniqueKey;
    }
}
