package com.bichri.services;

import com.bichri.dtos.AccAPIResponseDto;
import com.bichri.dtos.AccountDto;
import com.bichri.dtos.ProviderDto;
import com.bichri.entities.Account;
import com.bichri.exceptions.AccountAPIException;
import com.bichri.mappers.AccountMapper;
import com.bichri.repos.AccountRepo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;

@Service
@Transactional
@AllArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepo accountRepo;
    private final AccountMapper accountMapper;
    private final AccountAPIClient accountAPIClient;

    @Override
    public AccountDto saveAccount(AccountDto account) {

        Account check = accountRepo.findByCodeProvider(account.getCodeProvider());
        if(check != null){
            throw new AccountAPIException(HttpStatus.ALREADY_REPORTED, "Account already exists");
        }
        else {
            Random random = new Random();
            int rdNumber = random.nextInt(999);
            String headerCode = String.join("-", "ACC", String.valueOf(rdNumber), "00-");
            long nbAcc = accountRepo.count();
            ProviderDto provider = accountAPIClient.getProviderByCode(account.getCodeProvider());

            Account savedAcc = accountMapper.DtoToModel(account);
            savedAcc.setAccountNumber(headerCode + (nbAcc + 1));
            savedAcc.setCreatedAt(LocalDate.now());
            savedAcc.setCodeProvider(provider.getCodeProvider());
            accountRepo.save(savedAcc);

            return accountMapper.ModelToDto(savedAcc);
        }

    }

    @Override
    public AccountDto updateAccount(Long accountId, AccountDto updatedAccount) {

        Account account = accountRepo.findById(accountId).get();
        if(account == null){
            throw new AccountAPIException(HttpStatus.NOT_FOUND, "Account not found");
        }
        else {
            ProviderDto provider = accountAPIClient.getProviderByCode(updatedAccount.getCodeProvider());
            account.setBalance(updatedAccount.getBalance());
            account.setCodeProvider(provider.getCodeProvider());
            account.setUpdatedAt(LocalDate.now());
            accountRepo.save(account);
            return accountMapper.ModelToDto(account);
        }

    }

    @Override
    public void deleteAccount(Long accountId) {

        Account account = accountRepo.findById(accountId).
                orElseThrow(() -> new AccountAPIException(HttpStatus.NOT_FOUND, "Account not found"));

        if(account.getCreatedAt().isEqual(LocalDate.now())){
            accountRepo.delete(account);
        }
        else {
            account.setDeleted(true);
            accountRepo.save(account);
        }

    }

    @Override
    public AccAPIResponseDto getAccountById(Long accountId) {

        Account account = accountRepo.findById(accountId).get();

        ProviderDto providerDto = accountAPIClient.getProviderByCode(account.getCodeProvider());

        AccountDto accountDto = new AccountDto(
                account.getId(),
                account.getAccountNumber(),
                account.getBalance(),
                account.getCodeProvider()
        );

        AccAPIResponseDto accAPIResponseDto = new AccAPIResponseDto();
        accAPIResponseDto.setProviderDto(providerDto);
        accAPIResponseDto.setAccountDto(accountDto);

        return accAPIResponseDto;

    }

    @Override
    public AccountDto getAccountByAccountNumber(String accountNumber) {
        return accountMapper.ModelToDto(accountRepo.findByAccountNumber(accountNumber));
    }

    @Override
    public List<AccountDto> getActiveAccounts() {
        return accountMapper.ModelsToDtoList(accountRepo.getAllActiveAccounts());
    }

    @Override
    public void creditAccount(String codeProvider, double amount) {

        if(amount <= 0){
            throw new AccountAPIException(HttpStatus.BAD_REQUEST, "Amount must be greater than 0");
        }
        if(accountRepo.addToBalance(codeProvider, amount) == 0){
            throw new AccountAPIException(HttpStatus.NOT_FOUND, "Account not found");
        }
    }

    @Override
    public void debitAccount(String codeProvider, double amount) {

        if(amount <= 0){
            throw new AccountAPIException(HttpStatus.BAD_REQUEST, "Amount must be greater than 0");
        }
        if(accountRepo.minusToBalance(codeProvider, amount) < 0){
            throw new AccountAPIException(HttpStatus.NOT_FOUND, "No enough fund on balance");
        }
    }

}
