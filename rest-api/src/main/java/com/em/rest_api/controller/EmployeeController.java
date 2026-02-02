package com.em.rest_api.controller;

import com.em.rest_api.entity.Employee;
import com.em.rest_api.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import com.em.rest_api.dto.EmployeePatchDTO;
import com.em.rest_api.dto.EmployeeRequestDTO;
import com.em.rest_api.validation.OnCreateValidation;
import com.em.rest_api.validation.OnUpdateValidation;
import org.springframework.validation.annotation.Validated;

@RestController
@RequestMapping("/api/v1/employees")
@Tag(name = "Employee Management", description = "CRUD operations for employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;


    @GetMapping
    @Operation(summary = "Retrieve all employees")
    public ResponseEntity<List<Employee>> getAllEmployees() {
        List<Employee> employees = employeeService.findAllEmployees();
        return ResponseEntity.ok(employees);
    }


    @GetMapping("/{id}")
    @Operation(summary = "Retrieve employee by ID")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        Employee employee = employeeService.findEmployeeById(id);
        return ResponseEntity.ok(employee);
    }


    @PostMapping
    @Operation(summary = "Create a new employee")
    public ResponseEntity<Employee> createEmployee(
            @Validated(OnCreateValidation.OnCreate.class) @RequestBody EmployeeRequestDTO dto) {

        Employee createdEmployee = employeeService.createEmployee(dto);
        return new ResponseEntity<>(createdEmployee, HttpStatus.CREATED);
    }


    @PutMapping("/{id}")
    @Operation(summary = "Update a complete employee record")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable Long id,
            @Validated(OnUpdateValidation.OnUpdate.class) @RequestBody EmployeeRequestDTO dto) {

        Employee updatedEmployee = employeeService.updateEmployee(id, dto);
        return ResponseEntity.ok(updatedEmployee);
    }


    @PatchMapping("/{id}/department")
    @Operation(summary = "Update employee department (PATCH)")
    public ResponseEntity<Employee> patchEmployeeDepartment(
            @PathVariable Long id,
            @Valid @RequestBody EmployeePatchDTO dto) {

        Employee updatedEmployee =
                employeeService.patchEmployeeDepartment(id, dto.getDepartment());

        return ResponseEntity.ok(updatedEmployee);
    }


    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an employee")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }


    @PostMapping("/{id}/picture")
    @Operation(summary = "Upload employee profile picture")
    public ResponseEntity<String> uploadProfilePicture(@PathVariable Long id, @RequestParam("file") MultipartFile file) throws IOException {
        employeeService.uploadProfilePicture(id, file.getBytes());
        return ResponseEntity.ok("Profile picture uploaded successfully");
    }

    @GetMapping("/{id}/picture")
    @Operation(summary = "Fetch employee profile picture (uses caching)")
    public ResponseEntity<byte[]> fetchProfilePicture(@PathVariable Long id) {
        byte[] imageData = employeeService.fetchProfilePicture(id);
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG) // Assuming JPEG for simplicity
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"profile_picture.jpg\"")
                .body(imageData);
    }



    @GetMapping("/cookie")
    @Operation(summary = "Endpoint that returns a cookie")
    public ResponseEntity<String> getCookieEndpoint(HttpServletResponse response) {
        Cookie cookie = new Cookie("api_session_id", "sample-cookie-value-12345");
        cookie.setHttpOnly(true);
        cookie.setMaxAge(3600); // 1 hour
        cookie.setPath("/");
        response.addCookie(cookie);
        return ResponseEntity.ok("Cookie has been set in the response header.");
    }
}
