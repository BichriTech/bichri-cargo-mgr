package com.bichri.controllers;

import com.bichri.dtos.PackageDto;
import com.bichri.dtos.TravelDto;
import com.bichri.services.PackageService;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.net.URI;
import java.util.List;

@RestController
@AllArgsConstructor
@CrossOrigin("*")
public class PackageController {

    private PackageService packageService;

    @PostMapping("/packages/save")
    public ResponseEntity<PackageDto> savingPackages(@RequestBody PackageDto packageDto){
        URI uri = URI.create(ServletUriComponentsBuilder.fromCurrentContextPath().path("/packages/save").toUriString());
        return ResponseEntity.created(uri).body(packageService.savePackage(packageDto));

    }

    @PostMapping(path = "/packages/image-upload", consumes = {MediaType.MULTIPART_FORM_DATA_VALUE,
            MediaType.IMAGE_PNG_VALUE, MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<String> uploadingPackageImage(@RequestPart("file") MultipartFile file) throws IOException {

        return ResponseEntity.ok().body(packageService.uploadPackageImage(file));
    }

    @GetMapping(path = "/packages/image-view/{id}", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> gettingPackageImage(@PathVariable("id") String packageId) throws IOException {
        return ResponseEntity.ok().body(packageService.getPackageImage(packageId));
    }

    @PutMapping("/packages/{id}")
    public ResponseEntity<PackageDto> updatingPackages(@PathVariable("id") String packageId, @RequestBody PackageDto updatedPackage){
        URI uri = URI.create(ServletUriComponentsBuilder.fromCurrentContextPath().path("/packages").toUriString());
        return ResponseEntity.created(uri).body(packageService.updatePackage(packageId, updatedPackage));
    }

    @GetMapping("/packages")
    public ResponseEntity<List<PackageDto>> gettingAllPackages(){
        return ResponseEntity.ok().body(packageService.getAllCurrentsPackages());
    }

    @GetMapping("/packages/by/{code}")
    public ResponseEntity<PackageDto> gettingPackageByCode(@PathVariable("code") String codePackage){
        return ResponseEntity.ok(packageService.getPackageByCode(codePackage));
    }

    @PutMapping("/packages/payed/{code}")
    public ResponseEntity<Void> markingPayedPackage(@PathVariable("code") String packageCode){
        packageService.markPackagePayed(packageCode);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/packages/pending/{code}")
    public ResponseEntity<String> markingPendingPackage(@PathVariable("code") String packageCode){
        packageService.markPendingPackage(packageCode);
        return ResponseEntity.ok().build();
    }
}
