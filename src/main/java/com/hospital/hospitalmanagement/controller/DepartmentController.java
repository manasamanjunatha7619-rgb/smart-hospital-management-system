
package com.hospital.hospitalmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import com.hospital.hospitalmanagement.entity.Department;
import com.hospital.hospitalmanagement.service.DepartmentService;

@Controller
public class DepartmentController {

    private final DepartmentService departmentService;

    // Constructor
    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    // Display all departments
    @GetMapping("/departments")
    public String showDepartments(Model model) {

        model.addAttribute("departments",
                departmentService.getAllDepartments());

        return "departments";
    }

    // Show new department form
    @GetMapping("/departments/new")
    public String showDepartmentForm(Model model) {

        model.addAttribute("department", new Department());

        return "department-form";
    }

    // Save new department
    @PostMapping("/departments/save")
    public String saveDepartment(
            @ModelAttribute Department department) {

        departmentService.saveDepartment(department);

        return "redirect:/departments";
    }

    // Show edit department form
    @GetMapping("/departments/edit/{id}")
    public String editDepartmentForm(
            @PathVariable Long id, Model model) {

        model.addAttribute("department",
                departmentService.getDepartmentById(id));

        return "department-edit";
    }

    // Update department
    @PostMapping("/departments/update")
    public String updateDepartment(
            @ModelAttribute Department department) {

        departmentService.saveDepartment(department);

        return "redirect:/departments";
    }

    // Delete department
    @GetMapping("/departments/delete/{id}")
    public String deleteDepartment(@PathVariable Long id) {

        departmentService.deleteDepartment(id);

        return "redirect:/departments";
    }
}
