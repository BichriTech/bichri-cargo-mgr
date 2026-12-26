package com.bichri.entities;

import com.bichri.enums.PaymentMethod;
import com.bichri.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Document("payment")
public class Payment {

    @Id
    private String id;
    @Indexed(unique = true)
    private String invoiceNumber;
    private Date invoiceDate;
    private double totalAmount;
    private String amountInLetter;
    private String codeClient;
    private String packageCode;
    private PaymentMethod paymentMethod;
    private PaymentStatus paymentStatus;
    @CreatedDate
    private LocalDateTime createdDate;
    @LastModifiedDate
    private LocalDateTime updatedDate;
}
