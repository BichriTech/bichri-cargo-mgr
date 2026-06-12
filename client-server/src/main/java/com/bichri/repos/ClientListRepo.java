package com.bichri.repos;

import com.bichri.readOnlyRepo.ReadOnlyRepository;
import dbviews.ClientList;
import org.springframework.data.jpa.repository.Query;


import java.util.List;

public interface ClientListRepo extends ReadOnlyRepository<ClientList, Long> {
    @Query(value = "select * from client_list", nativeQuery = true)
    List<ClientList> listClient();

}
