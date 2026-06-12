package com.bichri.mappers;

import com.bichri.dtos.AccountDto;
import com.bichri.entities.Account;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.Date;
import java.util.List;

@Mapper(componentModel = "spring", imports = Date.class)
public interface AccountMapper {

    AccountMapper INSTANCE = Mappers.getMapper(AccountMapper.class);

    AccountDto ModelToDto(Account account);
    Account DtoToModel(AccountDto accountDto);
    List<AccountDto> ModelsToDtoList(List<Account> accounts);
}
