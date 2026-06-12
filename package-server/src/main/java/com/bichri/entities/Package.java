package com.bichri.entities;

import com.bichri.enums.PackageStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Document("package")
public class Package {

    @Id
    private String id;
    @Indexed(unique = true)
    private String packageCode;
    private LocalDate receiveDate;
    private double weight;
    private int nbPackage;
    private double price;
    private String details;
    private String packageImage;
    @CreatedDate
    private LocalDateTime createdDate;
    @LastModifiedDate
    private LocalDateTime updatedDate;
    private String codeClient;
    private String travelCode;
    private PackageStatus packageStatus;
}
