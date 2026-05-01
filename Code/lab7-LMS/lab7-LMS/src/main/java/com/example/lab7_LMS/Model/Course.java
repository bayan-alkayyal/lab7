package com.example.lab7_LMS.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Course {

    @NotEmpty(message = "Id is required")
    @Size(min = 4 , max = 4, message = "Id must be exactly 4 characters")
    private String id ;

    @NotEmpty(message = "Name is required")
    private String name ;

    @NotNull(message = "Number of hours is required")
    private int numOfHours ;

    @NotNull(message = "Capacity is required")
    private int capacity ;

    @NotNull(message = "Enrolled count is required" )
    private int enrolledCount;
}
