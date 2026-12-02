package com.rabtech.hospital.repository;
import com.rabtech.hospital.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PatientRepository extends JpaRepository<Patient,Long> {}
