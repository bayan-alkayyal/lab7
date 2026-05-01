package com.example.lab7_LMS.Controller;

import com.example.lab7_LMS.Api.ApiResponse;
import com.example.lab7_LMS.Model.Course;
import com.example.lab7_LMS.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping("/get")
    public ResponseEntity<?> getCourse(){
        return ResponseEntity.status(200).body(courseService.getCourses());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@RequestBody @Valid Course course , Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        courseService.addCourse(course);
        return ResponseEntity.status(200).body(new ApiResponse("Course added successfully !"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity deleteCourse(@PathVariable String id){

        boolean isDeleted = courseService.deleteCourse(id);

        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Course deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Course not found"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable String id , @RequestBody @Valid Course course , Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdated = courseService.updateCourse(id,course);

        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("Course updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Course not found"));
    }

    @GetMapping("/get-name/{name}")
    public ResponseEntity<?> getCourseByName(@PathVariable String name){
        Course course = courseService.getCourseByName(name);

        if(course == null){
            return ResponseEntity.status(200).body(new ApiResponse("Course not found"));
        }
        return ResponseEntity.status(200).body(course);
    }

    @GetMapping("/available/{name}")
    public ResponseEntity<?> isCourseAvailable(@PathVariable String name){

        boolean isAvailable = courseService.isCourseAvailable(name);

        if(isAvailable){
            return ResponseEntity.status(200).body(new ApiResponse("Course is available"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Course is not available"));
    }

    @PostMapping("/enroll/{name}")
    public ResponseEntity<String> enrollStudent(@PathVariable String name) {

        boolean isEnrolled = courseService.enrollStudent(name);

        if (isEnrolled) {
            return ResponseEntity.ok("Enrolled successfully");
        }

        return ResponseEntity.badRequest().body("Can not enroll");
    }

    @GetMapping("/hours/{hours}")
    public ResponseEntity<?>  getCourseHours(@PathVariable int hours){
        return ResponseEntity.status(200).body(courseService.getCourseHours(hours));
    }













}
