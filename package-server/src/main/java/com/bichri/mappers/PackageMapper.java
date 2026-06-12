package com.bichri.mappers;

import com.bichri.dtos.PackageDto;
import com.bichri.entities.Package;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.Date;
import java.util.List;

@Mapper(componentModel = "spring", imports = Date.class)
public interface PackageMapper {

    PackageMapper INSTANCE = Mappers.getMapper(PackageMapper.class);

    PackageDto ModelToDto(Package packageMd);
    Package DtoToModel(PackageDto packageDto);
    List<PackageDto> ModelsToDtoList(List<Package> packages);
}
