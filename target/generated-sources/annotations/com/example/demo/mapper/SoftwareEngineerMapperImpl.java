package com.example.demo.mapper;

import com.example.demo.entity.SoftwareEngineerEntity;
import com.example.demo.model.SoftwareEngineer;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-04T18:10:31+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 24.0.1 (Oracle Corporation)"
)
@Component
public class SoftwareEngineerMapperImpl implements SoftwareEngineerMapper {

    @Override
    public SoftwareEngineer mapToDto(SoftwareEngineerEntity softwareEngineerEntity) {
        if ( softwareEngineerEntity == null ) {
            return null;
        }

        SoftwareEngineer softwareEngineer = new SoftwareEngineer();

        softwareEngineer.setId( softwareEngineerEntity.getId() );
        softwareEngineer.setName( softwareEngineerEntity.getName() );
        softwareEngineer.setTechStack( softwareEngineerEntity.getTechStack() );

        return softwareEngineer;
    }

    @Override
    public SoftwareEngineerEntity mapToEntity(SoftwareEngineer softwareEngineer) {
        if ( softwareEngineer == null ) {
            return null;
        }

        SoftwareEngineerEntity softwareEngineerEntity = new SoftwareEngineerEntity();

        softwareEngineerEntity.setId( softwareEngineer.getId() );
        softwareEngineerEntity.setName( softwareEngineer.getName() );
        softwareEngineerEntity.setTechStack( softwareEngineer.getTechStack() );

        return softwareEngineerEntity;
    }
}
