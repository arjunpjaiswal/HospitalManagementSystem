package org.example.hospitalmanagementsystem.controllers;

import org.example.hospitalmanagementsystem.models.Patient;
import org.example.hospitalmanagementsystem.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {
    @Autowired
    private PatientService patientService;// autowired will give the object of
                                          // patient service class over here

    @GetMapping
public Page<Patient> getAllPatients(@RequestParam(defaultValue ="0")int page,
                                    @RequestParam(defaultValue ="2" )int size ){
    System.out.println("Fetch the patients");
    return patientService.getAllPatient(page,size);
}
@PostMapping
public Patient createPatient(@RequestBody Patient patient){
    System.out.println("Creating patient");
    return patientService.createPatient(patient);
}
@GetMapping("/{id}")
public Patient getPatientById(@PathVariable Long id){
    System.out.println("Fetching id by ID");
    return patientService.getPatientById(id);
}
@DeleteMapping("/{id}")
public void deletePatient(@PathVariable Long id){
        patientService.deletePatient(id);
}
@PutMapping("/{id}")
    public void updatePatient(@PathVariable Long id,@RequestBody Patient patient){
patientService.updatePatient(id,patient);
}
}

