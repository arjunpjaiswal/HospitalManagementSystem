package org.example.hospitalmanagementsystem.service;

import org.example.hospitalmanagementsystem.models.Doctor;
import org.example.hospitalmanagementsystem.repository.DoctorRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    private static final Logger logger =
            LoggerFactory.getLogger(DoctorService.class);

    @Autowired
    private DoctorRepository doctorRepository;

    public Page<Doctor> getAllDoctors(int page, int size) {

        logger.info("Fetching all doctors");

        try {

            logger.debug("Inside service layer for fetching all doctors");

            Pageable pageable = PageRequest.of(page, size);

            Page<Doctor> result = doctorRepository.findAll(pageable);

            logger.info("Successfully fetched all doctors");

            return result;

        } catch (Exception e) {

            logger.error(
                    "An error occurred while fetching all doctors: {}",
                    e.getMessage(),
                    e
            );

            return null;
        }
    }

    public Doctor getDoctorById(Long id) {

        logger.info("Fetching doctor with id: {}", id);

        try {

            Optional<Doctor> doctor = doctorRepository.findById(id);

            logger.info("Successfully fetched doctor with id: {}", id);

            return doctor.orElse(null);

        } catch (Exception e) {

            logger.error(
                    "An error occurred while fetching doctor with id {}: {}",
                    id,
                    e.getMessage(),
                    e
            );

            return null;
        }
    }

    public Doctor createDoctor(Doctor doctor) {

        logger.info("Creating new Doctor");

        try {

            Doctor savedDoctor = doctorRepository.save(doctor);

            logger.info("doctor created successfully");

            logger.debug("Created doctor details: {}", doctor);

            return doctor;

        } catch (Exception e) {

            logger.error(
                    "An error occurred while creating doctor: {}",
                    e.getMessage(),
                    e
            );

            return null;
        }
    }

    public void deleteDoctor(Long id) {

        logger.info("Deleting doctor with id: {}", id);

        try {

            doctorRepository.deleteById(id);

            logger.info("Successfully deleted doctor with id: {}", id);

        } catch (Exception e) {

            logger.error(
                    "An error occurred while deleting doctor with id {}: {}",
                    id,
                    e.getMessage(),
                    e
            );
        }
    }

    public Doctor updateDoctor(Long id, Doctor updatedDoctor) {

        logger.info("Updating doctor with id: {}", id);

        try {

            Optional<Doctor> existingDoctor = doctorRepository.findById(id);

            if (existingDoctor.isPresent()) {

                Doctor d = existingDoctor.get();

                d.setName(updatedDoctor.getName());
                d.setSpeciality(updatedDoctor.getSpeciality());

                doctorRepository.save(d);

                logger.info("Successfully updated doctor with id: {}", id);

                return updatedDoctor;

            } else {

                logger.error("Doctor with the ID {} not found ", id);

                return null;
            }

        } catch (Exception e) {

            logger.error(
                    "An error occurred while updating doctor with id {}: {}",
                    id,
                    e.getMessage(),
                    e
            );

            return null;
        }
    }
}