package com.bichri.services;

import com.bichri.dtos.ProviderDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "PROVIDER-SERVER")
public interface ProviderFeignClient {

    @GetMapping("/providers/by/{code}")
    ProviderDto getProviderByCode(@PathVariable("code") String providerCode);
}
