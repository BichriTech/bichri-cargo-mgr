package com.bichri.services;

import com.bichri.dtos.TravelAPIResponseDto;
import com.bichri.dtos.TravelDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "TRAVEL-SERVER")
public interface TravelFeignClient {

    @GetMapping("/travels/by/{code}")
    TravelAPIResponseDto getTravelByCode(@PathVariable("code") String travelCode);
}
