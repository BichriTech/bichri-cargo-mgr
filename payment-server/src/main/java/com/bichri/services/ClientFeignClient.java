package com.bichri.services;

import com.bichri.dtos.ClientDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "CLIENT-SERVER")
public interface ClientFeignClient {

    @GetMapping("/clients/by/{code}")
    ClientDto getClientByCode(@PathVariable("code") String clientCode);
}
