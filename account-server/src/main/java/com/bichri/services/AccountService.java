package com.bichri.services;

import com.bichri.dtos.AccAPIResponseDto;
import com.bichri.dtos.AccountDto;

import java.util.List;

public interface AccountService {

    AccountDto saveAccount(AccountDto account);
    AccountDto updateAccount(Long accountId, AccountDto updatedAccount);
    void deleteAccount(Long accountId);
    AccAPIResponseDto getAccountById(Long accountId);
    AccountDto getAccountByAccountNumber(String accountNumber);
    List<AccountDto> getActiveAccounts();

    void creditAccount(String codeProvider, double amount);

    void debitAccount(String codeProvider, double amount);
}
