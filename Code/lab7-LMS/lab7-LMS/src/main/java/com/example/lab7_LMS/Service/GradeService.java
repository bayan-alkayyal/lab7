package com.example.lab7_LMS.Service;

import com.example.lab7_LMS.Model.Course;
import com.example.lab7_LMS.Model.Grade;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class GradeService {

    ArrayList<Grade> grades = new ArrayList<>();

    public ArrayList<Grade> getGrade(){
        return grades ;
    }

    public void addGrade(Grade grade){
        grades.add(grade);
    }

    public boolean deleteGrade(String id){
        for(int i = 0 ; i < grades.size() ; i++){
            if(grades.get(i).getId().equals(id)){
                grades.remove(grades.get(i));
                return true ;
            }
        }
        return false ;
    }

    public boolean updateGrade(String id , Grade grade){
        for(int i = 0 ; i < grades.size() ; i++){
            if(grades.get(i).getId().equals(id)){
                grades.set(i,grade);
                return true ;
            }
        }
        return false ;
    }

    public Grade getStudentGrade(String studentId , String courseId){
        for(int i = 0 ; i < grades.size() ; i++){
            if(grades.get(i).getStudentId().equals(studentId) && grades.get(i).getCourseId().equals(courseId)){
                return grades.get(i);
            }
        }
        return null ;
    }

    public Grade getTopStudentGrade() {
        if (grades.isEmpty()) {
            return null;
        }

        Grade top = grades.get(0);

        for (int i = 1; i < grades.size(); i++) {

            Grade current = grades.get(i);
            if (current.getGrade() > top.getGrade()) {
                top = current;
            }
        }
        return top;
    }

    public ArrayList<Grade> getGradesAbove(double grade){
        ArrayList<Grade> gradeList = new ArrayList<>();
        for (int i = 0 ; i < grades.size(); i++){
            if(grades.get(i).getGrade() >= grade){
                gradeList.add(grades.get(i));
            }
        }
        return gradeList ;
    }

    public double getAllGradesAverage() {
        if (grades.isEmpty()) {
            return 0;
        }

        double sum = 0;
        for (int i = 0; i < grades.size(); i++) {
            sum += grades.get(i).getGrade();
        }
        return sum / grades.size();
    }



}
