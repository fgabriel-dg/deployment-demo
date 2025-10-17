package com.example.demo.repository.dao;

import com.example.demo.entity.SoftwareEngineerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SoftwareEngineerRepository extends JpaRepository<SoftwareEngineerEntity, Integer> {

}
