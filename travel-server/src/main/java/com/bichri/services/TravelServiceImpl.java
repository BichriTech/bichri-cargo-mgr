package com.bichri.services;

import com.bichri.dtos.ProviderDto;
import com.bichri.dtos.TravelAPIResponseDto;
import com.bichri.dtos.TravelDto;
import com.bichri.entities.Travel;
import com.bichri.enums.TravelStatus;
import com.bichri.exceptions.TravelAPIException;
import com.bichri.mappers.TravelMapper;
import com.bichri.repos.TravelRepo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;

@Service
@Transactional
@AllArgsConstructor
public class TravelServiceImpl implements TravelService {

    private final TravelRepo travelRepo;
    private final TravelMapper travelMapper;
    private final ProviderFeignClient providerFeignClient;

    @Override
    public TravelDto scheduleTravel(TravelDto travel) {

        Travel check = travelRepo.findByDepartureDateAndArrivalDateAndOriginAndDestinationAndCodeProvider
                (travel.getDepartureDate(),travel.getArrivalDate(), travel.getOrigin(), travel.getDestination(),
                        travel.getCodeProvider());

        if(check != null){
            throw new TravelAPIException(HttpStatus.CONFLICT, "Travel already scheduled");
        }
        else {
            Random random = new Random();
            int rdNumber = random.nextInt(999);
            String headerCode = String.join("-", "TRV", String.valueOf(rdNumber), "00-");
            long nbTrav = travelRepo.count();
            ProviderDto provider = providerFeignClient.getProviderByCode(travel.getCodeProvider());

            Travel savedTravel = travelMapper.DtoToModel(travel);
            savedTravel.setTravelCode(headerCode + (nbTrav + 1));
            savedTravel.setCreatedAt(LocalDate.now());
            savedTravel.setCodeProvider(provider.getCodeProvider());
            savedTravel.setStatus(TravelStatus.OPENED);
            travelRepo.save(savedTravel);

            return travelMapper.ModelToDto(savedTravel);
        }
    }

    @Override
    public TravelDto updateTravel(Long travelId, TravelDto updatedTravel) {

        Travel travel = travelRepo.findById(travelId)
                .orElseThrow(() -> new TravelAPIException(HttpStatus.NOT_FOUND, "Travel not found"));

        ProviderDto provider = providerFeignClient.getProviderByCode(updatedTravel.getCodeProvider());

        travel.setDepartureDate(updatedTravel.getDepartureDate());
        travel.setArrivalDate(updatedTravel.getArrivalDate());
        travel.setOrigin(updatedTravel.getOrigin());
        travel.setDestination(updatedTravel.getDestination());
        travel.setCodeProvider(provider.getCodeProvider());
        travel.setStatus(updatedTravel.getStatus());
        travel.setUpdatedAt(LocalDate.now());

        travelRepo.save(travel);
        return travelMapper.ModelToDto(travel);
    }

    @Override
    public void deleteTravel(Long travelId) {

        Travel travel = travelRepo.findById(travelId).
                orElseThrow(() -> new TravelAPIException(HttpStatus.NOT_FOUND, "Travel not found"));

        if(travel.getCreatedAt().isEqual(LocalDate.now())){
            travelRepo.delete(travel);
        }
        else {
            travel.setDeleted(true);
            travelRepo.save(travel);
        }

    }

    @Override
    public TravelAPIResponseDto getTravelById(Long travelId) {

        Travel travel = travelRepo.findById(travelId)
                .orElseThrow(() -> new TravelAPIException(HttpStatus.NOT_FOUND, "Travel not found"));

        ProviderDto providerDto = providerFeignClient.getProviderByCode(travel.getCodeProvider());

        TravelDto travelDto = new TravelDto(

                travel.getId(),
                travel.getTravelCode(),
                travel.getDepartureDate(),
                travel.getArrivalDate(),
                travel.getOrigin(),
                travel.getDestination(),
                travel.getStatus(),
                travel.getCodeProvider()
        );

        TravelAPIResponseDto travelAPIResponseDto = new TravelAPIResponseDto();
        travelAPIResponseDto.setProviderDto(providerDto);
        travelAPIResponseDto.setTravelDto(travelDto);

        return travelAPIResponseDto;
    }

    @Override
    public List<TravelDto> getCurrentTravels() {
        return travelMapper.ModelsToDtoList(travelRepo.getAllCurrentTravel());
    }

    @Override
    public TravelAPIResponseDto getTravelByCode(String travelCode) {
        Travel travel = travelRepo.findByTravelCode(travelCode);

        if (travel == null) {
            throw new TravelAPIException(HttpStatus.NOT_FOUND, "Travel not found");
        }

        ProviderDto provDto = providerFeignClient.getProviderByCode(travel.getCodeProvider());

        TravelDto travelDto = new TravelDto(

                travel.getId(),
                travel.getTravelCode(),
                travel.getDepartureDate(),
                travel.getArrivalDate(),
                travel.getOrigin(),
                travel.getDestination(),
                travel.getStatus(),
                travel.getCodeProvider()
        );

        TravelAPIResponseDto travelAPIResponseDto = new TravelAPIResponseDto();
        travelAPIResponseDto.setProviderDto(provDto);
        travelAPIResponseDto.setTravelDto(travelDto);

        return travelAPIResponseDto;
    }

    @Override
    public void closeTravel(Long travelId) {
        Travel travel = travelRepo.findById(travelId).orElseThrow(
                () -> new TravelAPIException(HttpStatus.NOT_FOUND, "Travel id " + travelId + " not found")
        );
        travel.setStatus(TravelStatus.CLOSED);

    }

    @Override
    public void openTravel(Long travelId) {
        Travel travel = travelRepo.findById(travelId).orElseThrow(
                () -> new TravelAPIException(HttpStatus.NOT_FOUND, "Travel id " + travelId + " not found")
        );
        travel.setStatus(TravelStatus.OPENED);

    }
}