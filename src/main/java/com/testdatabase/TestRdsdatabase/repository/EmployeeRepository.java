package com.testdatabase.TestRdsdatabase.repository;

import com.testdatabase.TestRdsdatabase.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository
        extends JpaRepository<Employee, Long> {
}
