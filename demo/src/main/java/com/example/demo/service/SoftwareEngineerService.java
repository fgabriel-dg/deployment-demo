package com.example.demo.service;

import com.example.demo.customexception.SoftwareEngineerNotFoundException;
import com.example.demo.entity.SoftwareEngineerEntity;
import com.example.demo.mapper.SoftwareEngineerMapper;
import com.example.demo.model.SoftwareEngineer;
import com.example.demo.repository.dao.SoftwareEngineerRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SoftwareEngineerService {

    private final SoftwareEngineerRepository softwareEngineerRepository;

    public List<SoftwareEngineer> getAllSoftwareEngineer (){
        return softwareEngineerRepository.findAll().stream()
                .map(SoftwareEngineerMapper.INSTANCE::mapToDto)
                .sorted(Comparator.comparing(SoftwareEngineer::getId))
                .collect(Collectors.toList());
    }

    public String create(SoftwareEngineer request) {
        SoftwareEngineerEntity softwareEngineerEntity = SoftwareEngineerMapper.INSTANCE.mapToEntity(request);
        softwareEngineerRepository.save(softwareEngineerEntity);
        return "Software Engineer: " + request.getName() + " is inserted in record.";
    }

    public SoftwareEngineer getEngineerById(Integer id) {
        return SoftwareEngineerMapper.INSTANCE.mapToDto(softwareEngineerRepository.findById(id).orElseThrow(
                () -> new SoftwareEngineerNotFoundException("Software Engineer that have id: " + id + " is not found")));
    }

    public String update(Integer id, SoftwareEngineer request) {

        SoftwareEngineerEntity existingSoftwareEngineerEntity = softwareEngineerRepository.findById(id).orElseThrow(
                () -> new SoftwareEngineerNotFoundException("Software Engineer that have id: " + id + " is not found"));

        request.setId(existingSoftwareEngineerEntity.getId());
        softwareEngineerRepository.save(SoftwareEngineerMapper.INSTANCE.mapToEntity(request));
        return String.format("Software Engineer with id: %d is Successfully update", id);
    }

    public String delete(Integer id) {
        softwareEngineerRepository.deleteById(id);
        return String.format("Software Engineer with id: %d is Successfully deleted", id);
    }
}
