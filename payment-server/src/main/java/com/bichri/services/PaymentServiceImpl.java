package com.bichri.services;

import com.bichri.dtos.ClientDto;
import com.bichri.dtos.PackageDto;
import com.bichri.dtos.PaymentDto;
import com.bichri.dtos.TravelAPIResponseDto;
import com.bichri.entities.Payment;
import com.bichri.enums.PaymentStatus;
import com.bichri.exceptions.PaymentAPIException;
import com.bichri.mappers.PaymentMapper;
import com.bichri.repos.PaymentRepo;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Random;

@Service
@Transactional
@AllArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentMapper paymentMapper;
    private final PaymentRepo paymentRepo;
    private final ClientFeignClient clientFeignClient;
    private final PackageFeignClient packageFeignClient;
    private final AccountFeignClient accountFeignClient;
    private final TravelFeignClient travelFeignClient;

    @Override
    public PaymentDto savePayment(PaymentDto paymentDto) {

        Payment checkPayment = paymentRepo.findByPackageCode(paymentDto.getPackageCode());
        if(checkPayment != null){
            throw new PaymentAPIException(HttpStatus.CONFLICT, "Payment already process for this package");
        }
        else {

            Random random = new Random();
            int rdNumber = random.nextInt(999);
            String header = String.join("-", "IVC", String.valueOf(rdNumber), "00");
            long nbPay = paymentRepo.count();

            ClientDto client = clientFeignClient.getClientByCode(paymentDto.getCodeClient());
            PackageDto pack = packageFeignClient.getPackageByCode(paymentDto.getPackageCode());

            Payment savedPay = paymentMapper.DtoToModel(paymentDto);
            savedPay.setCodeClient(client.getCodeClient());
            savedPay.setPackageCode(pack.getPackageCode());
            savedPay.setInvoiceNumber(header + (nbPay + 1));
            savedPay.setPaymentStatus(PaymentStatus.RECEIVED);
            paymentRepo.save(savedPay);
            packageFeignClient.markPayPackage(pack.getPackageCode());

            /*
            *  Update provider account balance
            *    */

            try {
                TravelAPIResponseDto travel = travelFeignClient.getTravelByCode(pack.getTravelCode());
                accountFeignClient.creditAccount(travel.getTravelDto().getCodeProvider(), savedPay.getTotalAmount());

            } catch (Exception e) {
                paymentRepo.delete(savedPay);
                packageFeignClient.markPendingPackage(pack.getPackageCode());
                throw new PaymentAPIException(HttpStatus.BAD_GATEWAY, "Payment not saved: the provider account could not be updated");
            }

            return  paymentMapper.ModelToDto(savedPay);

        }

    }

    @Override
    public PaymentDto updatePayment(String paymentId, PaymentDto updatedPayment) {
        return null;
    }

    @Override
    public List<PaymentDto> displayAllPayment() {
        return paymentMapper.ModelsToDtoList(paymentRepo.getAllPayments());
    }

    @Override
    public void cancelPayment(String invoiceNumber) {

        Payment payment = paymentRepo.findByInvoiceNumber(invoiceNumber);
        if(payment == null){
            throw new PaymentAPIException(HttpStatus.NOT_FOUND, "Payment not found");
        }

        PackageDto pack = packageFeignClient.getPackageByCode(payment.getPackageCode());

        TravelAPIResponseDto travel = travelFeignClient.getTravelByCode(pack.getTravelCode());
        accountFeignClient.debitAccount(travel.getTravelDto().getCodeProvider(), payment.getTotalAmount());
        packageFeignClient.markPendingPackage(payment.getPackageCode());

        paymentRepo.delete(payment);
    }


}
