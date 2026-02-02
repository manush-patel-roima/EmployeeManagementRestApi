package com.em.rest_api.service;

import com.em.rest_api.entity.Employee;
import com.em.rest_api.exception.ResourceNotFoundException;
import com.em.rest_api.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.em.rest_api.dto.EmployeeRequestDTO;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employee> findAllEmployees() {
        return employeeRepository.findAll();
    }

    @Cacheable(value = "employees", key = "#id")
    public Employee findEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID: " + id));
    }

    public Employee createEmployee(EmployeeRequestDTO dto) {
        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        return employeeRepository.save(employee);
    }

    @Transactional
    @CachePut(value = "employees", key = "#id")
    public Employee updateEmployee(Long id, EmployeeRequestDTO dto) {
        Employee employee = findEmployeeById(id);

        employee.setName(dto.getName());
        employee.setDepartment(dto.getDepartment());

        if (dto.getEmail() != null) {
            employee.setEmail(dto.getEmail());
        }

        return employeeRepository.save(employee);
    }

    @Transactional
    public Employee patchEmployeeDepartment(Long id, String department) {
        Employee employee = findEmployeeById(id);
        employee.setDepartment(department);
        return employeeRepository.save(employee);
    }

    @CacheEvict(value = "employees", key = "#id")
    public void deleteEmployee(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Employee not found with ID: " + id);
        }
        employeeRepository.deleteById(id);
    }


    @Transactional
    @CachePut(value = "employeeImages", key = "#id")
    public Employee uploadProfilePicture(Long id, byte[] imageData) {
        Employee employee = findEmployeeById(id);
        employee.setProfilePicture(imageData);
        return employeeRepository.save(employee);
    }

    @Cacheable(value = "employeeImages", key = "#id")
    public byte[] fetchProfilePicture(Long id) {
        Employee employee = findEmployeeById(id);
        if (employee.getProfilePicture() == null) {
            throw new ResourceNotFoundException("Profile picture not found for employee ID: " + id);
        }
        return employee.getProfilePicture();
    }
}