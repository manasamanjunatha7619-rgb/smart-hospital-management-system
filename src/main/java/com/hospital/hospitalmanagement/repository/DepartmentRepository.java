
package com.hospital.hospitalmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hospital.hospitalmanagement.entity.Department;

public interface DepartmentRepository
        extends JpaRepository<Department, Long> {
}
