package com.example.lab7_LMS.Service;

import com.example.lab7_LMS.Model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class StudentService {

    ArrayList<Student> students = new ArrayList<>();

    public ArrayList<Student> getStudents(){
        return students ;
    }

    public void addStudent(Student student){
        students.add(student);
    }

    public boolean deleteStudent(String id){
        for(int i = 0 ; i < students.size() ; i++){
            if(students.get(i).getId().equals(id)){
                students.remove(students.get(i));
                return true ;
            }
        }
        return false ;
    }

    public boolean updateStudent(String id , Student student){
        for(int i = 0 ; i <students.size() ; i++){
            if(students.get(i).getId().equals(id)){
                students.set(i,student);
                return true ;
            }
        }
        return false ;
    }

    public Student getStudentByName(String name){
        for(int i = 0 ; i < students.size() ; i++){
            if(students.get(i).getName().equalsIgnoreCase(name)){
                return students.get(i);
            }
        }
        return null ;
    }

    public ArrayList<Student> getmajor(String major){
        ArrayList<Student> majorList = new ArrayList<>();
        for(int i = 0 ; i < students.size() ; i++){
            if(students.get(i).getMajor().equals(major)){
                majorList.add(students.get(i));
            }
        }
        return majorList ;
    }

}
