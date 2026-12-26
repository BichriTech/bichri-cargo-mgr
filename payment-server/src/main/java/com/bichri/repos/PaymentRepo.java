package com.bichri.repos;

import com.bichri.entities.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface PaymentRepo extends MongoRepository<Payment, String> {

    long count();

    @Query("{ 'paymentStatus': { $ne: 'CANCELLED' } }")
    List<Payment> getAllPayments();

    Payment findByPackageCode(String packageCode);

    Payment findByInvoiceNumber(String invoiceNumber);
}
