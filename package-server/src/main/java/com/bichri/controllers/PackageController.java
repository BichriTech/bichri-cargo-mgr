package com.bichri.controllers;

import com.bichri.dtos.ClientDto;
import com.bichri.dtos.PackageDto;
import com.bichri.services.PackageService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@AllArgsConstructor
public class PackageController {

    private PackageService packageService;

    @PostMapping("/packages/save")
    public ResponseEntity<PackageDto> savingPackages(@RequestBody PackageDto packageDto){
        URI uri = URI.create(ServletUriComponentsBuilder.fromCurrentContextPath().path("/packages/save").toUriString());
        return ResponseEntity.created(uri).body(packageService.savePackage(packageDto));

    }
}
