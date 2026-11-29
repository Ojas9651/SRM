package com.example.userservice.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendOtpEmail(String toEmail, String name, String otp){
        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(toEmail);
        message.setSubject("Shree Ram Grocery Mart - Your Sign up OTP");
        message.setText(
                "Hello " + name + "," +
                        "\n\nYour OTP for Shree Ram Grocery Mart Sign Up is: " + otp +
                        "\n\nIt will expire in 5 minutes." +
                        "\n\nThanks, \nShree Ram Grocery Mart Team"
        );

        System.out.println("Otp is sent : " +  otp);
        //mailSender.send(message);
    }
}
