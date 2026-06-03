package com.rh.conges.config;

import com.rh.conges.model.Department;
import com.rh.conges.model.Employee;
import com.rh.conges.repository.DepartmentRepository;
import com.rh.conges.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

/**
 * Seeds default employees and departments for development if the DB is empty.
 */
@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedDatabase(
            EmployeeRepository employeeRepository,
            DepartmentRepository departmentRepository) {

        return args -> {
            // Skip if data already exists
            if (employeeRepository.count() > 0) return;

            // --- Departments ---
            Department rh = new Department();
            rh.setName("Ressources Humaines");
            rh.setDescription("Département RH");
            rh = departmentRepository.save(rh);

            Department it = new Department();
            it.setName("Informatique");
            it.setDescription("Département IT");
            it = departmentRepository.save(it);

            Department ops = new Department();
            ops.setName("Opérations");
            ops.setDescription("Département Opérations");
            ops = departmentRepository.save(ops);

            // --- Admin ---
            Employee admin = new Employee();
            admin.setFirstName("Admin");
            admin.setLastName("RH");
            admin.setEmail("admin@company.com");
            admin.setJobTitle("Responsable RH");
            admin.setHireDate(LocalDate.of(2020, 1, 1));
            admin.setDepartment(rh);
            admin = employeeRepository.save(admin);

            // Update department manager
            rh.setManager(admin);
            departmentRepository.save(rh);

            // --- Manager ---
            Employee manager = new Employee();
            manager.setFirstName("Jean");
            manager.setLastName("Manager");
            manager.setEmail("manager@company.com");
            manager.setJobTitle("Chef de Projet");
            manager.setHireDate(LocalDate.of(2021, 3, 15));
            manager.setDepartment(it);
            manager = employeeRepository.save(manager);

            it.setManager(manager);
            departmentRepository.save(it);

            // --- Employee ---
            Employee emp = new Employee();
            emp.setFirstName("Marie");
            emp.setLastName("Dupont");
            emp.setEmail("employe@company.com");
            emp.setJobTitle("Développeur");
            emp.setHireDate(LocalDate.of(2022, 6, 1));
            emp.setDepartment(it);
            emp.setManager(manager);
            employeeRepository.save(emp);

            System.out.println("=== DataInitializer: 3 employees and 3 departments created ===");
        };
    }
}
