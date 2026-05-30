package org.example.hospitalmanagementsystem.service;

import org.example.hospitalmanagementsystem.models.Appointment;
import org.example.hospitalmanagementsystem.repository.AppointmentRepository;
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
public class AppointmentService {

    private static final Logger logger =
            LoggerFactory.getLogger(AppointmentService.class);

    @Autowired
    private AppointmentRepository appointmentRepository;

    public Page<Appointment> getAllAppointments(int page, int size) {

        logger.info("Fetching all appointments");

        try {

            logger.debug("Inside service layer: getAllAppointments");

            // interact with repository layer
            Pageable pageable = PageRequest.of(page, size);

            logger.info("Successfully fetched all appointments");

            return appointmentRepository.findAll(pageable);

        } catch (Exception e) {

            logger.error(
                    "Error occurred while fetching all appointments: {}",
                    e.getMessage(),
                    e
            );

            return null;
        }
    }

    public Appointment getAppointmentById(Long id) {

        logger.info("Fetching appointment with id: {}", id);

        try {

            logger.debug("Inside service layer: getAppointmentById");

            // interact with repository layer

            logger.info("Successfully fetched appointment with id: {}", id);

            Optional<Appointment> appointment =
                    appointmentRepository.findById(id);

            return appointment.orElse(null);

        } catch (Exception e) {

            logger.error(
                    "Error occurred while fetching appointment with id {}: {}",
                    id,
                    e.getMessage(),
                    e
            );

            return null;
        }
    }

    public Appointment createAppointment(Appointment appointment) {

        logger.info("Creating new appointment");

        try {

            logger.debug(
                    "Appointment request payload: {}",
                    appointment
            );

         Appointment savedAppointments=   appointmentRepository.save(appointment);

            // interact with repository layer

            logger.info("Appointment created successfully");

            return savedAppointments;

        } catch (Exception e) {

            logger.error(
                    "Error occurred while creating appointment: {}",
                    e.getMessage(),
                    e
            );

            return null;
        }
    }

    public void deleteAppointment(Long id) {

        logger.info("Deleting appointment with id: {}", id);

        try {

            // interact with repository layer

            appointmentRepository.deleteById(id);

            logger.info(
                    "Successfully deleted appointment with id: {}",
                    id
            );

        } catch (Exception e) {

            logger.error(
                    "Error occurred while deleting appointment with id {}: {}",
                    id,
                    e.getMessage(),
                    e
            );
        }
    }

    public Appointment updateAppointment(
            Long id,
            Appointment updatedAppointment
    ) {

        logger.info("Updating appointment with id: {}", id);

        try {

            Optional<Appointment> existingAppointment =
                    appointmentRepository.findById(id);

            if (existingAppointment.isPresent()) {

                Appointment a = existingAppointment.get();

                a.setDate(updatedAppointment.getDate());
                a.setDoctorId(updatedAppointment.getDoctorId());
                a.setPatientId(updatedAppointment.getPatientId());

                appointmentRepository.save(a);

                logger.info(
                        "Successfully updated Appointment with id: {}",
                        id
                );

                return a;

            } else {

                logger.error(
                        "Doctor with the ID {} not found ",
                        id
                );

                return null;
            }

        } catch (Exception e) {

            logger.error(
                    "Error occurred while updating appointment with id {}: {}",
                    id,
                    e.getMessage(),
                    e
            );

            return null;
        }
    }
}