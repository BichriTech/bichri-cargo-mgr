package com.bichri.dtos;

import com.bichri.enums.PackageStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class PackageDto {

    private String id;
    private String packageCode;
    private LocalDate receiveDate;
    private double weight;
    private int nbPackage;
    private double price;
    private String details;
    private String packageImage;
    private String codeClient;
    private String travelCode;
    private PackageStatus packageStatus;
}
