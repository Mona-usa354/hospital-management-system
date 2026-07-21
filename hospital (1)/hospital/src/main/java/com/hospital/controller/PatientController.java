package com.hospital.controller;

import com.hospital.entity.Patient;
import com.hospital.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
public class PatientController {

    @Autowired
    PatientRepository repo;

    @PostMapping("/add")
    public Patient add(@RequestBody Patient patient) {
        return repo.save(patient);
    }

    @GetMapping("/patients")
    public List<Patient> getAll() {
        return repo.findAll();
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable int id) {
        repo.deleteById(id);
    }

    @PutMapping("/update/{id}")
    public Patient update(@PathVariable int id, @RequestBody Patient patient) {

        Patient p = repo.findById(id).orElse(null);

        if (p != null) {
            p.setName(patient.getName());
            p.setAge(patient.getAge());
            p.setGender(patient.getGender());
            p.setDisease(patient.getDisease());
            p.setPhone(patient.getPhone());

            return repo.save(p);
        }

        return null;
    }
}