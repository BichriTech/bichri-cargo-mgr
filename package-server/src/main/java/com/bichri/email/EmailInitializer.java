package com.bichri.email;


import org.springframework.context.annotation.Bean;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

//@Component
public class EmailInitializer {
    private final EmailConfiguration emailConfiguration;

    public EmailInitializer(EmailConfiguration emailConfiguration) {
        this.emailConfiguration = emailConfiguration;

    }

    @Bean
    public JavaMailSender mailSender(){
        return new JavaMailSenderImpl();
    }
}
