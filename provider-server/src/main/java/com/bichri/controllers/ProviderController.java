package com.bichri.controllers;

import com.bichri.dbviews.ProviderList;
import com.bichri.dtos.ProviderDto;
import com.bichri.services.ProviderService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@AllArgsConstructor
@CrossOrigin("*")
public class ProviderController {

    private final ProviderService providerService;

    @PostMapping("/providers/save")
    public ResponseEntity<ProviderDto> savingProviders(@RequestBody ProviderDto provider){
        URI uri = URI.create(ServletUriComponentsBuilder.fromCurrentContextPath().path("/providers/save").toUriString());
        return ResponseEntity.created(uri).body(providerService.saveProvider(provider));

    }

    @PutMapping("/providers/{id}")
    public ResponseEntity<ProviderDto> updatingProviders(@PathVariable("id") Long providerId, @RequestBody ProviderDto updatedProvider){
        URI uri = URI.create(ServletUriComponentsBuilder.fromCurrentContextPath().path("/providers").toUriString());
        return ResponseEntity.created(uri).body(providerService.updateProvider(providerId, updatedProvider));
    }

    @GetMapping("/providers")
    public ResponseEntity<List<ProviderDto>> gettingProviders(){
        return ResponseEntity.ok().body(providerService.getProviderList());
    }

    @DeleteMapping("/providers/{id}")
    public ResponseEntity<String> deletingProviders(@PathVariable("id") Long providerId){
        providerService.deleteProvider(providerId);
        return ResponseEntity.ok("Provider has been deleted !");
    }

    @GetMapping("/providers/{id}")
    public ResponseEntity<ProviderDto> gettingProviderById(@PathVariable("id") Long providerId){
        return ResponseEntity.ok(providerService.getProviderById(providerId));
    }

    @GetMapping("/providers/by/{code}")
    public ResponseEntity<ProviderDto> gettingProviderByCode(@PathVariable("code") String providerCode){
        return ResponseEntity.ok(providerService.getProviderByCode(providerCode));
    }
}
