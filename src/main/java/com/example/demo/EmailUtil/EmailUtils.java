package com.example.demo.EmailUtil;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class EmailUtils {

    @Autowired
    private JavaMailSender sender;

    public void sendEmail(
            String to,
            String pwd){

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setTo(to);

        message.setSubject(
                "Temporary Password");

        message.setText(
                "Your temporary password is : "
                + pwd);

        sender.send(message);
    }
}