
package com.hospital.hospitalmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.hospital.hospitalmanagement.service.PatientService;
import com.hospital.hospitalmanagement.service.DoctorService;
import com.hospital.hospitalmanagement.service.AppointmentService;
import com.hospital.hospitalmanagement.service.DepartmentService;

@Controller
public class HomeController {

    private final PatientService patientService;
    private final DoctorService doctorService;
    private final AppointmentService appointmentService;
    private final DepartmentService departmentService;

    public HomeController(
            PatientService patientService,
            DoctorService doctorService,
            AppointmentService appointmentService,
            DepartmentService departmentService) {

        this.patientService = patientService;
        this.doctorService = doctorService;
        this.appointmentService = appointmentService;
        this.departmentService = departmentService;
    }

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("totalPatients",
                patientService.getAllPatients().size());

        model.addAttribute("totalDoctors",
                doctorService.getAllDoctors().size());

        model.addAttribute("totalAppointments",
                appointmentService.getAllAppointments().size());

        model.addAttribute("totalDepartments",
                departmentService.getAllDepartments().size());

        return "index";
    }
}
