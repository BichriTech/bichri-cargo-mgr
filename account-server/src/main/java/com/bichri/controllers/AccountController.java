package com.bichri.controllers;

import com.bichri.dtos.AccAPIResponseDto;
import com.bichri.dtos.AccountDto;
import com.bichri.dtos.ProviderDto;
import com.bichri.services.AccountService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@AllArgsConstructor
@CrossOrigin("*")
public class AccountController {

    private final AccountService accountService;

    @PostMapping("/accounts/save")
    public ResponseEntity<AccountDto> savingAccounts(@RequestBody AccountDto account){
        URI uri = URI.create(ServletUriComponentsBuilder.fromCurrentContextPath().path("/accounts/save").toUriString());
        return ResponseEntity.created(uri).body(accountService.saveAccount(account));

    }

    @PutMapping("/accounts/{id}")
    public ResponseEntity<AccountDto> updatingAccounts(@PathVariable("id") Long accountId, @RequestBody AccountDto updatedAccount){
        URI uri = URI.create(ServletUriComponentsBuilder.fromCurrentContextPath().path("/accounts").toUriString());
        return ResponseEntity.created(uri).body(accountService.updateAccount(accountId, updatedAccount));
    }

    @GetMapping("/accounts")
    public ResponseEntity<List<AccountDto>> gettingAccounts(){
        return ResponseEntity.ok().body(accountService.getActiveAccounts());
    }

    @DeleteMapping("/accounts/{id}")
    public ResponseEntity<String> deletingAccounts(@PathVariable("id") Long accountId){
        accountService.deleteAccount(accountId);
        return ResponseEntity.ok("Account has been deleted !");
    }

    @GetMapping("/accounts/{id}")
    public ResponseEntity<AccAPIResponseDto> gettingAccountById(@PathVariable("id") Long accountId){
        return ResponseEntity.ok(accountService.getAccountById(accountId));
    }

    @PutMapping("/accounts/credit/{codeProvider}")
    public ResponseEntity<Void> creditingAccount(@PathVariable("codeProvider") String codeProvider,
                                                 @RequestParam("amount") double amount) {
        accountService.creditAccount(codeProvider, amount);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/accounts/debit/{codeProvider}")
    public ResponseEntity<Void> debitingAccount(@PathVariable("codeProvider") String codeProvider,
                                                 @RequestParam("amount") double amount) {
        accountService.debitAccount(codeProvider, amount);
        return ResponseEntity.ok().build();
    }
}
