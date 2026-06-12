package com.bichri.repos;

import com.bichri.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepo extends JpaRepository<Client, Long> {

    long count();
    Client findByPhone(String phone);
    Client findByCodeClient(String clientCode);
    Client findByEmail(String email);



}
