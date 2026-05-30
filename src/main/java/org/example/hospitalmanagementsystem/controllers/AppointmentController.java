package org.example.hospitalmanagementsystem.controllers;

import org.example.hospitalmanagementsystem.models.Appointment;
import org.example.hospitalmanagementsystem.service.AppointmentService;
import org.example.hospitalmanagementsystem.service.WebhookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private WebhookService webhookService;

    @GetMapping
    public Page<Appointment> getAllAppointment(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "2") int size) {

        System.out.println("Fetching all appointments");
        return appointmentService.getAllAppointments(page, size);
    }

    @PostMapping
    public Appointment createAppointment(@RequestBody Appointment appointmentRequest) {

        System.out.println("Creating appointment");

        Appointment appointment =
                appointmentService.createAppointment(appointmentRequest);

        Map<String, Object> payload = new HashMap<>();
        payload.put("appointmentId", appointment.getId());
        payload.put("patientId", appointment.getPatientId());
        payload.put("doctorId", appointment.getDoctorId());
        payload.put("appointmentDate", appointment.getDate());

        String webhookUrl = "http://localhost:8081/webhook";
        webhookService.sendWebhook(webhookUrl, payload);

        return appointment;
    }

    @GetMapping("/{id}")
    public Appointment getAppointmentById(@PathVariable Long id) {
        System.out.println("Fetching appointment by ID");
        return appointmentService.getAppointmentById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteAppointment(@PathVariable Long id) {
        appointmentService.deleteAppointment(id);
    }

    @PutMapping("/{id}")
    public void updateAppointment(@PathVariable Long id,
                                  @RequestBody Appointment appointment) {
        appointmentService.updateAppointment(id, appointment);
    }
}