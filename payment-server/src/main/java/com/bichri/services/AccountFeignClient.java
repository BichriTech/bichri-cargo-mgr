package com.bichri.services;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "ACCOUNT-SERVER")
public interface AccountFeignClient {

    @PutMapping("/accounts/credit/{codeProvider}")
    void creditAccount(@PathVariable("codeProvider") String codeProvider,
                       @RequestParam("amount") double amount);

    @PutMapping("/accounts/debit/{codeProvider}")
    void debitAccount(@PathVariable("codeProvider") String codeProvider,
                       @RequestParam("amount") double amount);
}
