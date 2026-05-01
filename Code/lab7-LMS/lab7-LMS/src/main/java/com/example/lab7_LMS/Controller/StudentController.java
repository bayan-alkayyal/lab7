package com.example.lab7_LMS.Controller;

import com.example.lab7_LMS.Api.ApiResponse;
import com.example.lab7_LMS.Model.Student;
import com.example.lab7_LMS.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService ;

    @GetMapping("/get")
    public ResponseEntity<?> getStudent(){
        return ResponseEntity.status(200).body(studentService.getStudents());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody @Valid Student student , Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        studentService.addStudent(student);
        return ResponseEntity.status(200).body(new ApiResponse("Student added successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity deleteStudent(@PathVariable String id){

        boolean isDeleted = studentService.deleteStudent(id);

        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Student deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Student not found"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable String id , @RequestBody @Valid Student student , Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdated = studentService.updateStudent(id,student);

        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("Student updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Student not found"));
    }

    @GetMapping("/get-by-name/{name}")
    public ResponseEntity<?> getStudentByName(@PathVariable String name){
        return ResponseEntity.status(200).body(studentService.getStudentByName(name));
    }

    @GetMapping("/major/{major}")
    public ResponseEntity<?> getMajor(@PathVariable String major){
        return ResponseEntity.status(200).body(studentService.getmajor(major));
    }

}
