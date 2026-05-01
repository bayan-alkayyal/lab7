package com.example.lab7_LMS.Controller;

import com.example.lab7_LMS.Api.ApiResponse;
import com.example.lab7_LMS.Model.Assignment;
import com.example.lab7_LMS.Model.Grade;
import com.example.lab7_LMS.Service.AssignmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/assignment")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService ;

    @GetMapping("/get")
    public ResponseEntity<?> getAssignment(){
        return ResponseEntity.status(200).body(assignmentService.getAssignment());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addAssignment(@RequestBody @Valid Assignment assignment, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        assignmentService.addAssignment(assignment);
        return ResponseEntity.status(200).body(new ApiResponse("Assignment added successfully !"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity deleteAssignment(@PathVariable String id){

        boolean isDeleted = assignmentService.deleteAssignment(id);

        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Assignment deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Assignment not found"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateAssignment(@PathVariable String id , @RequestBody @Valid Assignment assignment , Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdated = assignmentService.updateAssignment(id,assignment);

        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("Assignment updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Assignment not found"));
    }

    @GetMapping("/get-title/{title}")
    public ResponseEntity<?> getAssignmentByTitle(@PathVariable String title){
        Assignment assignment = assignmentService.getAssignmentByTitle(title);

        if(assignment == null){
        return ResponseEntity.status(400).body(new ApiResponse("Assignment not found"));
        }
        return ResponseEntity.status(200).body(assignment);
    }

    @GetMapping("/status/{id}")
    public ResponseEntity<?> isAssignmentOpen(@PathVariable String id){
        boolean isOpen = assignmentService.isAssignmentOpen(id);

        if(isOpen){
            return ResponseEntity.status(200).body(new ApiResponse("Assignment is open"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Assignment is closed"));
    }

    @PutMapping("/close/{id}")
    public ResponseEntity<?> changeAssignmentsStatus(@PathVariable String id) {
        boolean ischanged = assignmentService.changeAssignmentsStatus(id);

        if(ischanged) {
            return ResponseEntity.status(200).body(new ApiResponse("Assignment closed successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Assignment not found"));
    }

    @GetMapping("/get-status/{status}")
    public ResponseEntity<?>  getAssignmentsByStatus(@PathVariable String status){
        return ResponseEntity.status(200).body(assignmentService.getAssignmentsByStatus(status));
    }




}
