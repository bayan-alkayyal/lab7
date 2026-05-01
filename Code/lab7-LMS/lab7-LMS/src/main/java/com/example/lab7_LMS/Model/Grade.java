package com.example.lab7_LMS.Model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Grade {

    @NotEmpty(message = "Grade id is required")
    private String id ;

    @NotEmpty(message = "Student id is required")
    private String studentId ;

    @NotEmpty(message = "Course id is required")
    private String courseId ;

    @NotNull(message = "Grade is required")
    @Max(value = 100 , message = "Grade must not exceed 100")
    private double grade ;

}
