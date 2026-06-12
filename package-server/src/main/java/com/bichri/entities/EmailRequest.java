package com.bichri.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class EmailRequest {
    private final String toEmail;
    private final String subject;
    private final String message;
}
