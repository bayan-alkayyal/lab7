package com.example.lab7_LMS.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Assignment {

    @NotEmpty(message = "Id is required")
    private String id ;

    @NotEmpty(message = "Title is required")
    private String title;

    @NotEmpty(message = "Description is required")
    private String description ;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dueDate ;

    @NotEmpty(message = "status is required")
    @Pattern(regexp = "(?i)^(open|closed)$", message = "Status must be OPEN or CLOSED")
    private String status ;

}
