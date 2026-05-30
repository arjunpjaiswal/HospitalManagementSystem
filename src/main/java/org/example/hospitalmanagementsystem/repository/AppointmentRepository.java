package org.example.hospitalmanagementsystem.repository;

import org.example.hospitalmanagementsystem.models.Appointment;
import org.example.hospitalmanagementsystem.models.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppointmentRepository extends JpaRepository <Appointment,Long>{

}
