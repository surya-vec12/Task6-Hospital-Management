package com.rabtech.hospital.controller;
import com.rabtech.hospital.entity.Doctor;import com.rabtech.hospital.repository.DoctorRepository;
import jakarta.validation.Valid;import org.springframework.http.HttpStatus;import org.springframework.web.bind.annotation.*;import java.util.List;
@RestController @RequestMapping("/api/doctors") @CrossOrigin(origins="http://localhost:5173")
public class DoctorController {
 private final DoctorRepository repo;public DoctorController(DoctorRepository repo){this.repo=repo;}
 @GetMapping public List<Doctor> all(){return repo.findAll();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Doctor add(@Valid @RequestBody Doctor d){return repo.save(d);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){repo.deleteById(id);}
}
