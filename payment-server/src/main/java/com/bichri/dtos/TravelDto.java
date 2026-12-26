package com.bichri.dtos;

import com.bichri.enums.TravelStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TravelDto {

    private Long id;
    private String travelCode;
    private LocalDate departureDate;
    private LocalDate arrivalDate;
    private String origin;
    private String destination;
    private TravelStatus status;
    private String codeProvider;
}
