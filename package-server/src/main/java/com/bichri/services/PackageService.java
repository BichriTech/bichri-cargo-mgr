package com.bichri.services;

import com.bichri.dtos.PackAPIResponseDto;
import com.bichri.dtos.PackageDto;
import com.bichri.entities.EmailRequest;
import com.bichri.entities.SmsRequest;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface PackageService {

    PackageDto savePackage(PackageDto packageDto);

    void sendSms(SmsRequest smsRequest);

    void sendEmail(EmailRequest emailRequest);

    String uploadPackageImage(MultipartFile file) throws IOException;
    byte [] getPackageImage(String packageId) throws IOException;
    PackageDto updatePackage(String packageID, PackageDto updatedPackage);

    List<PackageDto> getAllCurrentsPackages();

    void cancelPackage(String packageCode) ;
    void setPackageReadyForPickUp(String packageCode);
    PackAPIResponseDto getPackageById(Long packageId);

    PackageDto getPackageByCode(String codePackage);

    void markPackagePayed(String packageCode);

    void markPendingPackage(String packageCode);
}
