package com.example.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entities.Student;
import com.example.demo.repositories.StudentRepository;

import java.util.*;

@Service
public class StudentService {

    @Autowired
    StudentRepository studentRepository;


    // ADD STUDENT
    public void saveStudent(Student student){
        studentRepository.saveStudent(student);
    }


    // GET ALL STUDENTS
    public List<Map<String,Object>> getStudents(){
        return studentRepository.getStudents();
    }


    // GET ONE STUDENT
    public Map<String,Object> getStudentById(int id){
        return studentRepository.getStudentById(id);
    }


    // UPDATE STUDENT
    public void updateStudent(Student student){
        studentRepository.updateStudent(student);
    }


    // DELETE STUDENT
    public void deleteStudent(int id){
        studentRepository.deleteStudent(id);
    }

}