
package com.hospital.hospitalmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import com.hospital.hospitalmanagement.entity.Doctor;
import com.hospital.hospitalmanagement.service.DoctorService;

@Controller
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    // Display all doctors
    @GetMapping("/doctors")
    public String getAllDoctors(Model model) {
        model.addAttribute("doctors",
                doctorService.getAllDoctors());
        return "doctors";
    }

    // Show doctor registration form
    @GetMapping("/doctors/new")
    public String showDoctorForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "doctor-form";
    }

    // Save doctor
    @PostMapping("/doctors/save")
    public String saveDoctor(
            @ModelAttribute("doctor") Doctor doctor) {

        doctorService.saveDoctor(doctor);
        return "redirect:/doctors";
    }

    // Delete doctor
    @GetMapping("/doctors/delete/{id}")
    public String deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return "redirect:/doctors";
    }

    // Show edit doctor form
    @GetMapping("/doctors/edit/{id}")
    public String editDoctorForm(
            @PathVariable Long id, Model model) {

        model.addAttribute("doctor",
                doctorService.getDoctorById(id));

        return "doctor-edit";
    }

    // Update doctor
    @PostMapping("/doctors/update")
    public String updateDoctor(
            @ModelAttribute("doctor") Doctor doctor) {

        doctorService.saveDoctor(doctor);
        return "redirect:/doctors";
    }
}
