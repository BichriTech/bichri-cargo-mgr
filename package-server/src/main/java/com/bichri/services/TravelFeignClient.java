package com.bichri.services;

import com.bichri.dtos.TravelDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "TRAVEL-SERVER")
public interface TravelFeignClient {

    @GetMapping("/travels/by/{code}")
    TravelDto getTravelByCode(@PathVariable("code") String travelCode);
}
