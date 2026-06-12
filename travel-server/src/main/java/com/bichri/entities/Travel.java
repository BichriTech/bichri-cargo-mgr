package com.bichri.entities;

import com.bichri.enums.TravelStatus;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class Travel extends EntityBase{

    @Column(unique = true, length = 50)
    private String travelCode;
    private LocalDate departureDate;
    private LocalDate arrivalDate;
    @Column(length = 50)
    private String origin;
    @Column(length = 50)
    private String destination;
    @Enumerated(EnumType.STRING)
    private TravelStatus status = TravelStatus.OPENED;
    private String codeProvider;
}
