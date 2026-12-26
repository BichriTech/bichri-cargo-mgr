package com.bichri.controllers;

import com.bichri.dtos.PackageDto;
import com.bichri.dtos.PaymentDto;
import com.bichri.services.PaymentService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@AllArgsConstructor
@CrossOrigin("*")
public class PaymentController {

    private PaymentService paymentService;

    @PostMapping("/payments/save")
    public ResponseEntity<PaymentDto> savingPayments(@RequestBody PaymentDto payment){
        URI uri = URI.create(ServletUriComponentsBuilder.fromCurrentContextPath().path("/payments/save").toUriString());
        return ResponseEntity.created(uri).body(paymentService.savePayment(payment));

    }

    @DeleteMapping("/payments/{id}")
    public ResponseEntity<String> cancellingPayment(@PathVariable("id") String invoiceNumber){
        paymentService.cancelPayment(invoiceNumber);
        return ResponseEntity.ok("Payment has been cancelled !");
    }
}
