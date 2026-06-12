package com.bichri.services;

import com.bichri.entities.EmailRequest;

public interface EmailSender {
    void sendEmail(EmailRequest emailRequest);

}
