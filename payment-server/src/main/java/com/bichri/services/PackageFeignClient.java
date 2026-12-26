package com.bichri.services;

import com.bichri.dtos.PackageDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(name = "PACKAGE-SERVER")
public interface PackageFeignClient {

    @GetMapping("/packages/by/{code}")
    PackageDto getPackageByCode(@PathVariable("code")String codePackage);

    @PutMapping("/packages/payed/{code}")
    void markPayPackage(@PathVariable("code")String packageCode);

    @PutMapping("/packages/pending/{code}")
    void markPendingPackage(@PathVariable("code")String packageCode);
}
