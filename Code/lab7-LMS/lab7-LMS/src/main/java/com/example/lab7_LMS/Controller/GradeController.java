package com.example.lab7_LMS.Controller;

import com.example.lab7_LMS.Api.ApiResponse;
import com.example.lab7_LMS.Model.Course;
import com.example.lab7_LMS.Model.Grade;
import com.example.lab7_LMS.Service.GradeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/grade")
@RequiredArgsConstructor
public class GradeController {
    private final GradeService gradeService ;


    @GetMapping("/get")
    public ResponseEntity<?> getGrade(){
        return ResponseEntity.status(200).body(gradeService.getGrade());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addGrade(@RequestBody @Valid Grade grade, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        gradeService.addGrade(grade);
        return ResponseEntity.status(200).body(new ApiResponse("Grade added successfully !"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity deleteGrade(@PathVariable String id){

        boolean isDeleted = gradeService.deleteGrade(id);

        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Grade deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Grade not found"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateGrade(@PathVariable String id , @RequestBody @Valid Grade grade , Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdated = gradeService.updateGrade(id,grade);

        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("Grade updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Grade not found"));
    }


    @GetMapping("/student-grade/{studentId}/{courseId}")
    public ResponseEntity<?> getStudentGrade(@PathVariable String studentId , @PathVariable String courseId){
        Grade grade = gradeService.getStudentGrade(studentId,courseId);

        if(grade == null){
            return ResponseEntity.status(400).body(new ApiResponse("Grade not found"));
        }
        return ResponseEntity.status(200).body(grade);
    }

    @GetMapping("/top-grade")
    public ResponseEntity<?> getTopStudentGrade() {

        Grade topGrade = gradeService.getTopStudentGrade();

        if (topGrade == null) {
            return ResponseEntity.status(404).body(new ApiResponse("No grades found"));
        }

        return ResponseEntity.status(200).body(topGrade);
    }

    @GetMapping("/get-grade-above/{grade}")
    public ResponseEntity<?> getGradeAbove(@PathVariable int grade){
        return ResponseEntity.status(200).body(gradeService.getGradesAbove(grade));
    }

    @GetMapping("/grades-average")
    public ResponseEntity<?> getAllGradesAverage() {
        double average = gradeService.getAllGradesAverage();
        return ResponseEntity.status(200).body(average);
    }












}
