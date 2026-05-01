package com.example.lab7_LMS.Service;

import com.example.lab7_LMS.Model.Teacher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class TeacherService {

    ArrayList<Teacher> teachers = new ArrayList<>();

    public ArrayList<Teacher> getTeachers(){
        return teachers ;
    }

    public void addTeacher(Teacher teacher){
        teachers.add(teacher);
    }

    public boolean deleteTeacher(String id){
        for(int i = 0 ; i < teachers.size() ; i++){
            if(teachers.get(i).getId().equals(id)){
                teachers.remove(teachers.get(i));
                return true ;
            }
        }
        return false ;
    }

    public boolean updateTeacher(String id , Teacher teacher){
        for(int i = 0 ; i < teachers.size() ; i++){
            if(teachers.get(i).getId().equals(id)){
                teachers.set(i,teacher);
                return true ;
            }
        }
        return false ;
    }

    public Teacher searchById(String id){
        for(int i = 0 ; i < teachers.size() ; i++){
            if(teachers.get(i).getId().equals(id)){
                return teachers.get(i);
            }
        }
        return null ;
    }

    public ArrayList<Teacher> getSalary(double salary){

        ArrayList<Teacher> salaryList = new ArrayList<>();
        for(int i = 0 ; i < teachers.size() ; i++){
            if(teachers.get(i).getSalary() >= salary){
                salaryList.add(teachers.get(i));
            }
        }
        return salaryList ;
    }



}
