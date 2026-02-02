package com.em.rest_api.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EmployeePatchDTO {

    @NotBlank(message = "Department cannot be blank")
    private String department;
}