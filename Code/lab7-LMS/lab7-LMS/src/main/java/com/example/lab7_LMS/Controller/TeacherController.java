package com.example.lab7_LMS.Controller;

import com.example.lab7_LMS.Api.ApiResponse;
import com.example.lab7_LMS.Model.Teacher;
import com.example.lab7_LMS.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/teacher")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService ;

    @GetMapping("/get")
    public ResponseEntity<?> getTeacher(){
        return ResponseEntity.status(200).body(teacherService.getTeachers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addTeacher(@RequestBody @Valid Teacher teacher , Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        teacherService.addTeacher(teacher);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher added successfully"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTeacher(@PathVariable String id){

        boolean isDeleted = teacherService.deleteTeacher(id);

        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Teacher deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Teacher not found"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateTeacher(@PathVariable String id , @RequestBody @Valid Teacher teacher , Errors errors){
        boolean isUpdate = teacherService.updateTeacher(id , teacher);

        if(isUpdate){
            return ResponseEntity.status(200).body(new ApiResponse("Teacher update successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Teacher not found"));
    }

    @GetMapping("search/{id}")
    public ResponseEntity<?> searchById(@PathVariable String id){

        Teacher teacher = teacherService.searchById(id);

        if(teacher == null){
            return ResponseEntity.status(400).body(new ApiResponse("Teacher not found"));
        }
        return ResponseEntity.status(200).body(teacher);
    }

    @GetMapping("/salary/{salary}")
    public ResponseEntity<?> getSalary(@PathVariable double salary){

        ArrayList<Teacher> s = teacherService.getSalary(salary);

        if(s.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("No teacher with this salary found"));
        }
        return ResponseEntity.status(200).body(s);
    }


}
