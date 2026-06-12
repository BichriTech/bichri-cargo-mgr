package com.bichri.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TravelAPIResponseDto {

    private ProviderDto providerDto;
    private TravelDto travelDto;
}
