package com.rabtech.hospital.controller;
import com.rabtech.hospital.entity.Patient;import com.rabtech.hospital.repository.PatientRepository;
import jakarta.validation.Valid;import org.springframework.http.HttpStatus;import org.springframework.web.bind.annotation.*;import java.util.List;
@RestController @RequestMapping("/api/patients") @CrossOrigin(origins="http://localhost:5173")
public class PatientController {
 private final PatientRepository repo;public PatientController(PatientRepository repo){this.repo=repo;}
 @GetMapping public List<Patient> all(){return repo.findAll();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Patient add(@Valid @RequestBody Patient p){return repo.save(p);}
 @PutMapping("/{id}") public Patient update(@PathVariable Long id,@Valid @RequestBody Patient p){
  Patient old=repo.findById(id).orElseThrow(()->new IllegalArgumentException("Patient not found"));
  old.setName(p.getName());old.setAge(p.getAge());old.setPhone(p.getPhone());old.setEmail(p.getEmail());return repo.save(old);
 }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){repo.deleteById(id);}
}
