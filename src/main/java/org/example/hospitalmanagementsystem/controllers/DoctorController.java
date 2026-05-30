package org.example.hospitalmanagementsystem.controllers;

import org.example.hospitalmanagementsystem.models.Doctor;
import org.example.hospitalmanagementsystem.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {

@Autowired
private DoctorService doctorService;
@GetMapping
public Page<Doctor> getAllDoctors(@RequestParam(defaultValue = "0")int page, @RequestParam(defaultValue = "2")int size){
    System.out.println("Fetching all doctors by their Id");

    return  doctorService.getAllDoctors(page,size);
}
@PostMapping
    public Doctor createDoctor(@RequestBody Doctor doctor){
    System.out.println("Creating Doctor");
    return doctorService.createDoctor(doctor);
}
@GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable Long id){
    System.out.println("Get doctor by id");
    return doctorService.getDoctorById(id);
}
@DeleteMapping("/{id}")
    public void deleteDoctor(@PathVariable Long id){

    System.out.println("Delete Doctor ");
    doctorService.deleteDoctor(id);
}
@PutMapping("/{id}")
    public void updateDoctor(@PathVariable Long id,@RequestBody Doctor doctor){
doctorService.updateDoctor(id,doctor);
}
}
