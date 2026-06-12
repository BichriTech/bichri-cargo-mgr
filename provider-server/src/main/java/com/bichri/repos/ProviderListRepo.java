package com.bichri.repos;

import com.bichri.dbviews.ProviderList;
import com.bichri.readOnlyRepo.ReadOnlyRepository;
import org.springframework.data.jpa.repository.Query;


import java.util.List;

public interface ProviderListRepo extends ReadOnlyRepository<ProviderList, Long> {
    @Query(value = "select * from provider_list", nativeQuery = true)
    List<ProviderList> ListProvider();

//    @Query(value = "select * from provider_list_account", nativeQuery = true)
//    List<ProviderList> ListProviderAndAccount();
}
