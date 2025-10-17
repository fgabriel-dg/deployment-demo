package com.example.demo.mapper;

import com.example.demo.entity.SoftwareEngineerEntity;
import com.example.demo.model.SoftwareEngineer;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface SoftwareEngineerMapper {

    SoftwareEngineerMapper INSTANCE = Mappers.getMapper(SoftwareEngineerMapper.class);

    SoftwareEngineer mapToDto(SoftwareEngineerEntity softwareEngineerEntity);

    SoftwareEngineerEntity mapToEntity(SoftwareEngineer softwareEngineer);
}
