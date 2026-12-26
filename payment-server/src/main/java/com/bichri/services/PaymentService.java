package com.bichri.services;

import com.bichri.dtos.PackageDto;
import com.bichri.dtos.PaymentDto;

import java.util.List;

public interface PaymentService {

    PaymentDto savePayment(PaymentDto paymentDto);
    PaymentDto updatePayment(String paymentId, PaymentDto updatedPayment);
    List<PackageDto> displayAllPayment();
    void cancelPayment(String invoiceNumber);
}
