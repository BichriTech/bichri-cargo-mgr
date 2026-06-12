package com.bichri.mappers;

import com.bichri.dtos.TravelDto;
import com.bichri.entities.Travel;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.Date;
import java.util.List;

@Mapper(componentModel = "spring", imports = Date.class)
public interface TravelMapper {

    TravelMapper INSTANCE = Mappers.getMapper(TravelMapper.class);

    TravelDto ModelToDto(Travel travel);
    Travel DtoToModel(TravelDto travelDto);
    List<TravelDto> ModelsToDtoList(List<Travel> travels);
}
