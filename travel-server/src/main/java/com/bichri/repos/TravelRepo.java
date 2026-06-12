package com.bichri.repos;

import com.bichri.entities.Travel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface TravelRepo extends JpaRepository<Travel, Long> {
    long count();
    Travel findByDepartureDate(LocalDate departureDate);
    Travel findByArrivalDate(LocalDate arrivalDate);
    Travel findByDepartureDateAndArrivalDateAndOriginAndDestinationAndCodeProvider(LocalDate departureDate,
                                                                                   LocalDate arrivalDate,
                                                                                   String origin,
                                                                                   String destination,
                                                                                   String codeProvider);

    @Query("select t from Travel t where t.isEnabled = true and t.isDeleted = false")
    List<Travel> getAllCurrentTravel();

    Travel findByTravelCode(String travelCode);
}
