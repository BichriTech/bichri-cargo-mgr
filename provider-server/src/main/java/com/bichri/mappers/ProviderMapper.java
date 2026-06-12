package com.bichri.mappers;

import com.bichri.dtos.ProviderDto;
import com.bichri.entities.Provider;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.Date;
import java.util.List;

@Mapper(componentModel = "spring", imports = Date.class)
public interface ProviderMapper {

    ProviderMapper INSTANCE = Mappers.getMapper(ProviderMapper.class);

    Provider DtoToModel(ProviderDto provider);
    ProviderDto ModelToDto(Provider provider);
    List<ProviderDto> ModelsToDto(List<Provider> providers);
}
