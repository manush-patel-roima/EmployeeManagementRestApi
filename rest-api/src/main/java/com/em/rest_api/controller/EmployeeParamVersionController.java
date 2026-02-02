package com.em.rest_api.controller;

import com.em.rest_api.entity.Employee;
import com.em.rest_api.service.EmployeeService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@Tag(name = "Employee Management - Param Versioning")
public class EmployeeParamVersionController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping(params = "version=1")
    public ResponseEntity<List<Employee>> getAllEmployeesV1() {
        return ResponseEntity.ok(employeeService.findAllEmployees());
    }

    @GetMapping(value = "/{id}", params = "version=1")
    public ResponseEntity<Employee> getEmployeeByIdV1(@PathVariable Long id) {
        return ResponseEntity.ok(employeeService.findEmployeeById(id));
    }
}