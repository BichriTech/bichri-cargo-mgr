package com.bichri.mappers;

import com.bichri.dtos.PaymentDto;
import com.bichri.entities.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.Date;
import java.util.List;

@Mapper(componentModel = "spring", imports = Date.class)
public interface PaymentMapper {

    PaymentMapper INSTANCE = Mappers.getMapper(PaymentMapper.class);

    PaymentDto ModelToDto(Payment payment);
    Payment DtoToModel (PaymentDto paymentDto);
    List<PaymentDto> ModelsToDtoList(List<Payment> payments);

}
