package com.bichri.mappers;

import com.bichri.dtos.ClientDto;
import com.bichri.entities.Client;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.Date;
import java.util.List;

@Mapper(componentModel = "spring", imports = Date.class)
public interface ClientMapper {

    ClientMapper INSTANCE = Mappers.getMapper(ClientMapper.class);

    Client DtoToModel(ClientDto clientDto);
    ClientDto ModelToDto(Client client);
    List<ClientDto> ModelsToDtoList(List<Client> clients);

}
