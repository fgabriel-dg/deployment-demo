package com.example.demo.controller;

import com.example.demo.model.SoftwareEngineer;
import com.example.demo.service.SoftwareEngineerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/software-engineers")
@RequiredArgsConstructor
public class SoftwareEnigineerController {

    private final SoftwareEngineerService softwareEngineerService;

    @GetMapping
    public List<SoftwareEngineer> getEngineers(){
        return softwareEngineerService.getAllSoftwareEngineer();
    }

    @PostMapping
    public ResponseEntity<String> create(@RequestBody SoftwareEngineer request){
        return ResponseEntity.ok(softwareEngineerService.create(request));
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<SoftwareEngineer> getEngineerById(@PathVariable Integer id){
        SoftwareEngineer softwareEngineer = softwareEngineerService.getEngineerById(id);
        return ResponseEntity.ok(softwareEngineer);
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<String> update(@PathVariable Integer id,
            @RequestBody SoftwareEngineer request){
        return ResponseEntity.ok(softwareEngineerService.update(id, request));
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id){
        return ResponseEntity.ok(softwareEngineerService.delete(id));
    }

}
