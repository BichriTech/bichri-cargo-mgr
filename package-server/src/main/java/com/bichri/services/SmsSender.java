package com.bichri.services;

import com.bichri.entities.SmsRequest;

public interface SmsSender {
    void sendSms(SmsRequest smsRequest);
}
