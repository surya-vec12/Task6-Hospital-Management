package com.rabtech.hospital.entity;
import jakarta.persistence.*;import jakarta.validation.constraints.NotNull;import java.time.LocalDateTime;
@Entity @Table(name="appointments")
public class Appointment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private Patient patient;
 @ManyToOne(optional=false) private Doctor doctor;
 @NotNull private LocalDateTime appointmentDate;
 private String status="BOOKED";
 public Appointment(){}
 public Long getId(){return id;} public Patient getPatient(){return patient;} public Doctor getDoctor(){return doctor;} public LocalDateTime getAppointmentDate(){return appointmentDate;} public String getStatus(){return status;}
 public void setPatient(Patient v){patient=v;} public void setDoctor(Doctor v){doctor=v;} public void setAppointmentDate(LocalDateTime v){appointmentDate=v;} public void setStatus(String v){status=v;}
}
