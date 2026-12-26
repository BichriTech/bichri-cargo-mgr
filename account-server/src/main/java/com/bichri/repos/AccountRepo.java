package com.bichri.repos;

import com.bichri.entities.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AccountRepo extends JpaRepository<Account, Long> {

    long count();
    Account findByAccountNumber(String accountNumber);
    Account findByCodeProvider(String codeProvider);

    @Query("select a from Account a where a.isDeleted = false and a.isEnabled = true")
    List<Account> getAllActiveAccounts();

    @Modifying
    @Query("update Account a set a.balance = a.balance + :amount where a.codeProvider = :code")
    int addToBalance(@Param("code") String codeProvider, @Param("amount") double amount);

    @Modifying
    @Query("update Account a set a.balance = a.balance - :amount where a.codeProvider = :code")
    int minusToBalance(@Param("code") String codeProvider, @Param("amount") double amount);

}
