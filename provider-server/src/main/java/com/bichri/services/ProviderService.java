package com.bichri.services;

import com.bichri.dbviews.ProviderList;
import com.bichri.dtos.ProviderDto;

import java.util.List;

public interface ProviderService {

    ProviderDto saveProvider(ProviderDto provider);
    ProviderDto updateProvider(Long providerId, ProviderDto updatedProvider);
    void deleteProvider(Long providerId);
    List<ProviderDto>  getProviderList();
    ProviderDto getProviderById(Long providerId);

    ProviderDto getProviderByCode(String providerCode);
}
