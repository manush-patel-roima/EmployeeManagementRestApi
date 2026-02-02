package com.em.rest_api.dto;

import com.em.rest_api.validation.OnCreateValidation;
import com.em.rest_api.validation.OnUpdateValidation;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class EmployeeRequestDTO {

    @NotBlank(groups = {OnCreateValidation.OnCreate.class, OnUpdateValidation.OnUpdate.class}, message = "Name cannot be blank")
    private String name;

    @NotBlank(groups = {OnCreateValidation.OnCreate.class}, message = "Email cannot be blank")
    @Email(groups = {OnCreateValidation.OnCreate.class, OnUpdateValidation.OnUpdate.class}, message = "Email should be valid")
    private String email;

    @NotBlank(groups = {OnCreateValidation.OnCreate.class, OnUpdateValidation.OnUpdate.class}, message = "Department cannot be blank")
    private String department;
}