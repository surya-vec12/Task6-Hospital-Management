package com.rabtech.hospital.repository;
import com.rabtech.hospital.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AppointmentRepository extends JpaRepository<Appointment,Long> {}
