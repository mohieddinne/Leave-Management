package com.rh.conges.controller;

import com.rh.conges.dto.EmployeeCreateDto;
import com.rh.conges.model.Department;
import com.rh.conges.model.Employee;
import com.rh.conges.repository.DepartmentRepository;
import com.rh.conges.repository.EmployeeRepository;
import com.rh.conges.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    private Employee buildFromDto(EmployeeCreateDto dto) {
        Employee employee = new Employee();
        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        employee.setJobTitle(dto.getJobTitle());
        employee.setHireDate(dto.getHireDate());
        if (dto.getDepartmentId() != null) {
            departmentRepository.findById(dto.getDepartmentId())
                    .ifPresent(employee::setDepartment);
        }
        if (dto.getManagerId() != null) {
            employeeRepository.findById(dto.getManagerId())
                    .ifPresent(employee::setManager);
        }
        return employee;
    }

    /**
     * Retrieves all employees
     * @return List of employees
     */
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    /**
     * Retrieves an employee by ID
     * @param id Employee ID
     * @return The found employee
     */
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        try {
            Employee employee = employeeService.getEmployeeById(id);
            return new ResponseEntity<>(employee, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Creates a new employee
     */
    @PostMapping
    public ResponseEntity<?> createEmployee(@RequestBody EmployeeCreateDto dto) {
        try {
            Employee employee = buildFromDto(dto);
            Employee saved = employeeService.saveEmployee(employee);
            return new ResponseEntity<>(saved, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(java.util.Map.of("message", e.getMessage()));
        }
    }

    /**
     * Updates an existing employee
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Long id, @RequestBody EmployeeCreateDto dto) {
        try {
            employeeService.getEmployeeById(id);
            Employee employee = buildFromDto(dto);
            employee.setId(id);
            Employee updated = employeeService.saveEmployee(employee);
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(java.util.Map.of("message", e.getMessage()));
        }
    }

    /**
     * Deletes an employee
     * @param id ID of the employee to delete
     * @return No content response
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        try {
            // Check if employee exists
            employeeService.getEmployeeById(id);

            // Delete the employee
            employeeService.deleteEmployee(id);

            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Retrieves employees by department
     * @param departmentId Department ID
     * @return List of employees in the department
     */
    @GetMapping("/department/{departmentId}")
    public ResponseEntity<List<Employee>> getEmployeesByDepartment(@PathVariable Long departmentId) {
        List<Employee> employees = employeeService.getEmployeesByDepartment(departmentId);
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    /**
     * Retrieves team members for a manager
     * @param managerId Manager ID
     * @return List of employees managed by the manager
     */
    @GetMapping("/team/{managerId}")
    public ResponseEntity<List<Employee>> getTeamMembers(@PathVariable Long managerId) {
        List<Employee> teamMembers = employeeService.getTeamMembers(managerId);
        return new ResponseEntity<>(teamMembers, HttpStatus.OK);
    }

    /**
     * Finds an employee by email
     * @param email Employee email
     * @return The found employee
     */
    @GetMapping("/email")
    public ResponseEntity<Employee> findByEmail(@RequestParam String email) {
        Employee employee = employeeService.findByEmail(email);
        if (employee != null) {
            return new ResponseEntity<>(employee, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Assigns an employee to a department
     * @param employeeId Employee ID
     * @param deptId Department ID
     * @return The updated employee
     */
    @PutMapping("/{employeeId}/department/{deptId}")
    public ResponseEntity<Employee> assignEmployeeToDepartment(
            @PathVariable Long employeeId,
            @PathVariable Long deptId) {
        try {
            Employee updatedEmployee = employeeService.assignToDepartment(employeeId, deptId);
            return new ResponseEntity<>(updatedEmployee, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
