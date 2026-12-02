package com.rabtech.hospital.repository;
import com.rabtech.hospital.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
public interface DoctorRepository extends JpaRepository<Doctor,Long> {}
