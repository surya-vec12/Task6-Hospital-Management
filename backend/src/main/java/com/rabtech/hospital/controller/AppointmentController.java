package com.rabtech.hospital.controller;
import com.rabtech.hospital.entity.*;import com.rabtech.hospital.repository.*;
import org.springframework.http.HttpStatus;import org.springframework.web.bind.annotation.*;import java.time.LocalDateTime;import java.util.List;
@RestController @RequestMapping("/api/appointments") @CrossOrigin(origins="http://localhost:5173")
public class AppointmentController {
 private final AppointmentRepository appointments;private final PatientRepository patients;private final DoctorRepository doctors;
 public AppointmentController(AppointmentRepository a,PatientRepository p,DoctorRepository d){appointments=a;patients=p;doctors=d;}
 @GetMapping public List<Appointment> all(){return appointments.findAll();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Appointment book(@RequestBody BookingRequest r){
  if(r.appointmentDate()==null||r.appointmentDate().isBefore(LocalDateTime.now()))throw new IllegalArgumentException("Appointment date must be in the future");
  Appointment a=new Appointment();
  a.setPatient(patients.findById(r.patientId()).orElseThrow(()->new IllegalArgumentException("Patient not found")));
  a.setDoctor(doctors.findById(r.doctorId()).orElseThrow(()->new IllegalArgumentException("Doctor not found")));
  a.setAppointmentDate(r.appointmentDate());a.setStatus("BOOKED");return appointments.save(a);
 }
 @PutMapping("/{id}/status") public Appointment status(@PathVariable Long id,@RequestBody StatusRequest r){
  Appointment a=appointments.findById(id).orElseThrow(()->new IllegalArgumentException("Appointment not found"));
  if(!List.of("BOOKED","COMPLETED","CANCELLED").contains(r.status()))throw new IllegalArgumentException("Invalid status");
  a.setStatus(r.status());return appointments.save(a);
 }
 public record BookingRequest(Long patientId,Long doctorId,LocalDateTime appointmentDate){}
 public record StatusRequest(String status){}
}
