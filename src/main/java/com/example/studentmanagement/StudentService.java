package com.example.studentmanagement;
import java.util.ArrayList;
import  java.util.List;

public class StudentService {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student){
        students.add(student);
    }

    public List<Student> getAllStudents(){
        return students;
    }

    public Student findStudentById(int id){
        for(Student s : students){
            if(s.getId() == id){
                return s;
            }
        }
        return null;
    }

    public boolean removeStudent(int id){
        Student student = findStudentById(id);
        if(student != null){
            students.remove(student);
            return true;
        }
        return false;
    }
}
