package com.bichri.repos;

import com.bichri.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ClientRepo extends JpaRepository<Client, Long> {

    long count();
    Client findByPhone(String phone);
    Client findByCodeClient(String clientCode);
    Client findByEmail(String email);

    @Query("select c from Client c where c.isEnabled = true and c.isDeleted = false order by c.id desc")
    List<Client> displayClients();



}
