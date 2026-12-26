package com.bichri.dtos;

import com.bichri.enums.PaymentMethod;
import com.bichri.enums.PaymentStatus;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class PaymentDto {

    private String id;
    private String invoiceNumber;
    private Date invoiceDate;
    private double totalAmount;
    private String amountInLetter;
    private String codeClient;
    private String packageCode;
    private PaymentMethod paymentMethod;
    private PaymentStatus paymentStatus;
}
