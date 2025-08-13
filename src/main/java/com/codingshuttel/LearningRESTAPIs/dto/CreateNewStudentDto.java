package com.codingshuttel.LearningRESTAPIs.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateNewStudentDto {

    @Size(min=3,max = 30 ,message = "Name should be 3 to 30  character")
    @NotBlank
    private String name;

    @Email
    @NotBlank(message = "Email is required")
    private String email;

}
