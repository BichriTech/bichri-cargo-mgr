package com.bichri.services;

import com.bichri.dtos.TravelAPIResponseDto;
import com.bichri.dtos.TravelDto;

import java.util.List;

public interface TravelService {
    TravelDto scheduleTravel(TravelDto travel);
    TravelDto updateTravel(Long travelId, TravelDto updatedTravel);
    void deleteTravel(Long travelId);
    TravelAPIResponseDto getTravelById(Long travelId);
    List<TravelDto> getCurrentTravels();

    TravelAPIResponseDto getTravelByCode(String travelCode);

    void closeTravel(Long travelId);

    void openTravel(Long travelId);
}
