package com.bichri.repos;

import com.bichri.entities.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AccountRepo extends JpaRepository<Account, Long> {

    long count();
    Account findByAccountNumber(String accountNumber);
    Account findByCodeProvider(String codeProvider);

    @Query("select a from Account a where a.isDeleted = false and a.isEnabled = true")
    List<Account> getAllActiveAccounts();

}
