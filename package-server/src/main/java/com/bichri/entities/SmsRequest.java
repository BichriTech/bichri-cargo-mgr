package com.bichri.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class SmsRequest {

    private final String phoneNumber;
    private final String message;
}
