package com.example.lab7_LMS.Service;

import com.example.lab7_LMS.Model.Assignment;
import com.example.lab7_LMS.Model.Grade;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class AssignmentService {
    ArrayList<Assignment> assignments = new ArrayList<>();

    public ArrayList<Assignment> getAssignment(){
        return assignments ;
    }

    public void addAssignment(Assignment assignment){
        assignments.add(assignment);
    }

    public boolean deleteAssignment(String id){
        for(int i = 0 ; i < assignments.size() ; i++){
            if(assignments.get(i).getId().equals(id)){
                assignments.remove(assignments.get(i));
                return true ;
            }
        }
        return false ;
    }

    public boolean updateAssignment(String id , Assignment assignment){
        for(int i = 0 ; i < assignments.size() ; i++){
            if(assignments.get(i).getId().equals(id)){
                assignments.set(i,assignment);
                return true ;
            }
        }
        return false ;
    }

    public Assignment getAssignmentByTitle(String title){
        for(int i = 0 ; i < assignments.size() ; i++){
            if(assignments.get(i).getTitle().equalsIgnoreCase(title)){
                return assignments.get(i);
            }
        }
        return null ;
    }

    public boolean isAssignmentOpen(String id) {
        for (int i = 0; i < assignments.size(); i++) {
            if (assignments.get(i).getId().equals(id)) {
                return assignments.get(i).getStatus().equalsIgnoreCase("open");
            }
        }
        return false;
    }

    public boolean changeAssignmentsStatus(String id) {
       for(int i = 0 ; i < assignments.size() ; i++ ){
           if(assignments.get(i).getId().equals(id)) {
               assignments.get(i).setStatus("closed");
               return true ;
           }
       }
       return false;
    }

    public ArrayList<Assignment> getAssignmentsByStatus(String status){
        ArrayList<Assignment> assignmentsStatusList = new ArrayList<>();
        for(int i = 0 ; i < assignments.size() ; i++ ){
            if(assignments.get(i).getStatus().equalsIgnoreCase(status)){
                assignmentsStatusList.add(assignments.get(i));
            }
        }
        return assignmentsStatusList ;
    }











}
