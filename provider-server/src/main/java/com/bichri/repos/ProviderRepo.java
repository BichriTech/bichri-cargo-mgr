package com.bichri.repos;

import com.bichri.entities.Provider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProviderRepo extends JpaRepository<Provider, Long> {

    long count();
    Provider findByPhone(String phone);
    Provider findByCodeProvider(String providerCode);

    @Query("select p from Provider p where p.isEnabled = true  and p.isDeleted = false ")
    List<Provider> findActiveProviders();

}
