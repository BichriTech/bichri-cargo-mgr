package com.bichri.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PackAPIResponseDto {

    private PackageDto packageDto;
    private TravelDto travelDto;
    private ClientDto clientDto;

}
