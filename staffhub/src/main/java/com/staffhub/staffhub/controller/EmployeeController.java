package com.staffhub.staffhub.controller;

import com.staffhub.staffhub.model.Employee;
import com.staffhub.staffhub.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<Page<Employee>> getAllEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy) {
        return ResponseEntity.ok(employeeService.getAllEmployees(page, size, sortBy));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<Page<Employee>> searchByName(
            @RequestParam String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(employeeService.searchByName(name, page, size));
    }

    @GetMapping("/department/{deptId}")
    public ResponseEntity<List<Employee>> getByDepartment(@PathVariable Long deptId) {
        return ResponseEntity.ok(employeeService.getByDepartment(deptId));
    }

    @GetMapping("/salary")
    public ResponseEntity<List<Employee>> getAboveSalary(@RequestParam Double amount) {
        return ResponseEntity.ok(employeeService.getEmployeesAboveSalary(amount));
    }

    @GetMapping("/manager/{managerId}/subordinates")
    public ResponseEntity<List<Employee>> getSubordinates(@PathVariable Long managerId) {
        return ResponseEntity.ok(employeeService.getSubordinates(managerId));
    }

    @PostMapping
    public ResponseEntity<Employee> createEmployee(@Valid @RequestBody Employee employee) {
        return ResponseEntity.ok(employeeService.createEmployee(employee));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id,
                                                   @Valid @RequestBody Employee employee) {
        return ResponseEntity.ok(employeeService.updateEmployee(id, employee));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok("Employee deleted");
    }
}