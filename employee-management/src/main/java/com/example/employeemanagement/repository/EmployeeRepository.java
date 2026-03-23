package com.example.employeemanagement.repository;

import com.example.employeemanagement.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Find employee by email
    Optional<Employee> findByEmail(String email);

    // Find employees by department
    List<Employee> findByDepartment(String department);

    // Find employees by first name or last name
    List<Employee> findByFirstNameContainingOrLastNameContaining(String firstName, String lastName);

    // Custom query to find employees with salary greater than a certain amount
    @Query("SELECT e FROM Employee e WHERE e.salary > :salary")
    List<Employee> findEmployeesWithSalaryGreaterThan(@Param("salary") Double salary);

    // Check if email exists
    boolean existsByEmail(String email);
}