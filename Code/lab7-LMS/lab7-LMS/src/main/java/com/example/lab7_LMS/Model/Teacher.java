package com.example.lab7_LMS.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Teacher {
    @NotEmpty(message = "Id can not be empty")
    private String id ;

    @NotEmpty(message = "Name can not be empty")
    private String name ;

    @NotNull(message = "Salary can not be empty")
    private double salary ;
}
