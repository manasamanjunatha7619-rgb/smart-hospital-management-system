
package com.hospital.hospitalmanagement.controller;

import java.time.LocalDateTime;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.hospital.hospitalmanagement.entity.Appointment;
import com.hospital.hospitalmanagement.service.AppointmentService;
import com.hospital.hospitalmanagement.service.DoctorService;
import com.hospital.hospitalmanagement.service.PatientService;

@Controller
public class AppointmentController {

    private final AppointmentService appointmentService;
    private final PatientService patientService;
    private final DoctorService doctorService;

    public AppointmentController(
            AppointmentService appointmentService,
            PatientService patientService,
            DoctorService doctorService) {

        this.appointmentService = appointmentService;
        this.patientService = patientService;
        this.doctorService = doctorService;
    }

    // Display all appointments
    @GetMapping("/appointments")
    public String getAllAppointments(Model model) {

        model.addAttribute(
                "appointments",
                appointmentService.getAllAppointments()
        );

        return "appointments";
    }

    // Display appointment booking form
    @GetMapping("/appointments/new")
    public String showAppointmentForm(Model model) {

        model.addAttribute("patients", patientService.getAllPatients());
        model.addAttribute("doctors", doctorService.getAllDoctors());

        return "appointment-form";
    }

    // Save appointment
    @PostMapping("/appointments/save")
    public String saveAppointment(
            @RequestParam Long patientId,
            @RequestParam Long doctorId,
            @RequestParam String appointmentDate,
            @RequestParam String status,
            @RequestParam String reason) {

        Appointment appointment = new Appointment();

        appointment.setPatient(
                patientService.getPatientById(patientId)
                        .orElseThrow(() ->
                                new RuntimeException("Patient not found"))
        );

        appointment.setDoctor(
                doctorService.getDoctorById(doctorId)
                        
        );

        appointment.setAppointmentDate(
                LocalDateTime.parse(appointmentDate)
        );

        appointment.setStatus(status);
        appointment.setReason(reason);

        appointmentService.saveAppointment(appointment);

        return "redirect:/appointments";
    }
}
