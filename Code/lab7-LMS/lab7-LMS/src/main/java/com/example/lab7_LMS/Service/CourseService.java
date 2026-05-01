package com.example.lab7_LMS.Service;

import com.example.lab7_LMS.Model.Course;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CourseService {

    ArrayList<Course> courses = new ArrayList<>();

    public ArrayList<Course> getCourses(){
        return courses ;
    }

    public void addCourse(Course course){
        courses.add(course);
    }

    public boolean deleteCourse(String id){
        for(int i = 0 ; i < courses.size() ; i++){
            if(courses.get(i).getId().equals(id)){
                courses.remove(courses.get(i));
                return true ;
            }
        }
        return false ;
    }

    public boolean updateCourse(String id , Course course){
        for(int i = 0 ; i <courses.size() ; i++){
            if(courses.get(i).getId().equals(id)){
                courses.set(i,course);
                return true ;
            }
        }
        return false ;
    }

    public Course getCourseByName(String name){
        for(int i = 0 ; i < courses.size() ; i++){
            if(courses.get(i).getName().equals(name)){
                return courses.get(i);
            }
        }
        return null ;
    }

    public boolean isCourseAvailable(String name){
        for(int i = 0 ; i < courses.size() ; i++) {
            if (courses.get(i).getName().equals(name)){
                if(courses.get(i).getEnrolledCount() < courses.get(i).getCapacity()){
                    return true ;
                }
            }
        }
        return false ;
    }

    public boolean enrollStudent(String courseName) {
        for (int i = 0; i < courses.size(); i++) {
            Course course = courses.get(i);
            if (course.getName().equals(courseName)) {
                if (course.getEnrolledCount() < course.getCapacity()) {
                    course.setEnrolledCount(course.getEnrolledCount() + 1);
                    return true;
                }
                return false;
            }
        }
        return false;
    }


    public ArrayList<Course> getCourseHours(int hours){
        ArrayList<Course> hoursList = new ArrayList<>();

        for(int i = 0 ; i < courses.size() ; i++){
            if(courses.get(i).getNumOfHours() <= hours){
                hoursList.add(courses.get(i));
            }
        }
        return hoursList ;
    }










}
