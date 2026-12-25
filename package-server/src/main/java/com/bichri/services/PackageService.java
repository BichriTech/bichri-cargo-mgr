package com.bichri.services;

import com.bichri.dtos.PackAPIResponseDto;
import com.bichri.dtos.PackageDto;
import com.bichri.entities.EmailRequest;
import com.bichri.entities.SmsRequest;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface PackageService {

    PackageDto savePackage(PackageDto packageDto);

    void sendSms(SmsRequest smsRequest);

    void sendEmail(EmailRequest emailRequest);

    String uploadPackageImage(MultipartFile file) throws IOException;
    byte [] getPackageImage(String packageId) throws IOException;
    PackageDto updatePackage(String packageID, PackageDto updatedPackage);
    void cancelPackage(Long packageID) ;
    void setPackageReadyForPickUp(Long packageId);
    PackAPIResponseDto getPackageById(Long packageId);
}
