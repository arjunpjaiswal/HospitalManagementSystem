package org.example.hospitalmanagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.example.hospitalmanagementsystem.models.Doctor;
@Repository
public interface DoctorRepository extends JpaRepository<Doctor,Long> {
}
