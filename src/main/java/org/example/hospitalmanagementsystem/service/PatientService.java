package org.example.hospitalmanagementsystem.service;

import org.example.hospitalmanagementsystem.models.Patient;
import org.example.hospitalmanagementsystem.repository.PatientRepository;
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

public class PatientService {

    private static final Logger logger =
            LoggerFactory.getLogger(PatientService.class);

    @Autowired
    private PatientRepository patientRepository;

    public Page<Patient> getAllPatient(int page, int size) {

        logger.info("Fetching all patients");

        try {

            logger.debug("Inside service layer for fetching all patients");

            Pageable pageable = PageRequest.of(page, size);

            // interact with repository layer

            logger.info("Successfully fetched all patients");
            return patientRepository.findAll(pageable);

        } catch (Exception e) {

            logger.error(
                    "An error occurred while fetching all patients: {}",
                    e.getMessage(),
                    e
            );

            return null;
        }
    }

    public Patient getPatientById(Long id) {

        logger.info("Fetching patient with id: {}", id);

        try {

            // interact with repository layer

            Optional<Patient> patient = patientRepository.findById(id);

            logger.info("Successfully fetched patient with id: {}", id);

            return patient.orElse(null);

        } catch (Exception e) {

            logger.error(
                    "An error occurred while fetching patient with id {}: {}",
                    id,
                    e.getMessage(),
                    e
            );

            return null;
        }
    }

    public Patient createPatient(Patient patient) {

        logger.info("Creating new patient");

        try {

            // interact with repository layer

            patientRepository.save(patient);

            logger.info("Patient created successfully");
            logger.debug("Created patient details: {}", patient);

            return patient;

        } catch (Exception e) {

            logger.error(
                    "An error occurred while creating patient: {}",
                    e.getMessage(),
                    e
            );

            return null;
        }
    }

    public void deletePatient(Long id) {

        logger.info("Deleting patient with id: {}", id);

        try {

            // interact with repository layer

            patientRepository.deleteById(id);

            logger.info("Successfully deleted patient with id: {}", id);

        } catch (Exception e) {

            logger.error(
                    "An error occurred while deleting patient with id {}: {}",
                    id,
                    e.getMessage(),
                    e
            );
        }
    }

    public Patient updatePatient(Long id, Patient updatedPatient) {

        logger.info("Updating patient with id: {}", id);

        try {

            // interact with repository layer

            Optional<Patient> existingPatient =
                    patientRepository.findById(id);

            if (existingPatient.isPresent()) {

                Patient p = existingPatient.get();

                p.setName(updatedPatient.getName());
                p.setAge(updatedPatient.getAge());
                p.setGender(updatedPatient.getGender());

                patientRepository.save(p);

                logger.info(
                        "Successfully updated patient with id: {}",
                        id
                );

                return updatedPatient;

            } else {

                logger.error(
                        "Patient with the ID {} not found",
                        id
                );

                return null;
            }

        } catch (Exception e) {

            logger.error(
                    "An error occurred while updating patient with id {}: {}",
                    id,
                    e.getMessage(),
                    e
            );

            return null;
        }
    }
}