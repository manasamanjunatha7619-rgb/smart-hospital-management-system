
package com.hospital.hospitalmanagement.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.hospital.hospitalmanagement.entity.Patient;
import com.hospital.hospitalmanagement.service.PatientService;

@Controller
public class PatientController {

    @Autowired
    private PatientService patientService;

    // Display all patients
    @GetMapping("/patients")
    public String getAllPatients(Model model) {
        model.addAttribute("patients",
                patientService.getAllPatients());
        return "patients";
    }

    // Show patient registration form
    @GetMapping("/patients/new")
    public String showPatientForm(Model model) {
        model.addAttribute("patient", new Patient());
        return "patient-form";
    }

    // Save patient
    @PostMapping("/patients/save")
    public String savePatient(
            @ModelAttribute("patient") Patient patient) {

        patientService.savePatient(patient);
        return "redirect:/patients";
    }

    // Edit patient
    @GetMapping("/patients/edit/{id}")
    public String editPatient(@PathVariable Long id, Model model) {

        Patient patient = patientService.getPatientById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        model.addAttribute("patient", patient);

        return "patient-form";
    }
    

    // Delete patient
    @GetMapping("/patients/delete/{id}")
    public String deletePatient(@PathVariable Long id) {

        patientService.deletePatient(id);
        return "redirect:/patients";
    }
}
