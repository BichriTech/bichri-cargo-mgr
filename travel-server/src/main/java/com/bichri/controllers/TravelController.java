package com.bichri.controllers;


import com.bichri.dtos.TravelAPIResponseDto;
import com.bichri.dtos.TravelDto;
import com.bichri.services.TravelService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@AllArgsConstructor
@CrossOrigin("*")
public class TravelController {

    private final TravelService travelService;

    @PostMapping("/travels/save")
    public ResponseEntity<TravelDto> savingTravels(@RequestBody TravelDto travel){
        URI uri = URI.create(ServletUriComponentsBuilder.fromCurrentContextPath().path("/travels/save").toUriString());
        return ResponseEntity.created(uri).body(travelService.scheduleTravel(travel));

    }

    @PutMapping("/travels/{id}")
    public ResponseEntity<TravelDto> updatingTravels(@PathVariable("id") Long travelId, @RequestBody TravelDto updatedTravel){
        URI uri = URI.create(ServletUriComponentsBuilder.fromCurrentContextPath().path("/travels").toUriString());
        return ResponseEntity.created(uri).body(travelService.updateTravel(travelId, updatedTravel));
    }

    @GetMapping("/travels")
    public ResponseEntity<List<TravelDto>> gettingTravels(){
        return ResponseEntity.ok().body(travelService.getCurrentTravels());
    }

    @DeleteMapping("/travels/{id}")
    public ResponseEntity<String> deletingTravels(@PathVariable("id") Long travelId){
        travelService.deleteTravel(travelId);
        return ResponseEntity.ok("Travel has been deleted !");
    }

    @GetMapping("/travels/{id}")
    public ResponseEntity<TravelAPIResponseDto> gettingTravelById(@PathVariable("id") Long travelId){
        return ResponseEntity.ok(travelService.getTravelById(travelId));
    }

    @GetMapping("/travels/by/{code}")
    public ResponseEntity<TravelAPIResponseDto> gettingTravelByCode(@PathVariable("code") String travelCode){
        return ResponseEntity.ok(travelService.getTravelByCode(travelCode));
    }

    @PatchMapping("/travels/{id}/closed")
    public ResponseEntity<String> closeATravel(@PathVariable("id") Long travelId){
        travelService.closeTravel(travelId);
        return ResponseEntity.ok("Travel closed successfully !");
    }

    @PatchMapping("/travels/{id}/opened")
    public ResponseEntity<String> openATravel(@PathVariable("id") Long travelId){
        travelService.openTravel(travelId);
        return ResponseEntity.ok("Travel opened successfully !");
    }

}
