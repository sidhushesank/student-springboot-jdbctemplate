package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entities.Student;
import com.example.demo.services.StudentService;

import java.util.*;

@RestController
public class StudentController {

    @Autowired
    StudentService studentService;


    // ADD STUDENT
    @PostMapping("/save")
    public Map<String,String> saveStudent(@RequestBody Student student){

        studentService.saveStudent(student);

        return Map.of("message","Student added successfully");
    }


    // VIEW ALL STUDENTS
    @GetMapping("/students")
    public List<Map<String,Object>> getStudents(){

        return studentService.getStudents();
    }


    // GET ONE STUDENT
    
@GetMapping("/student")
public Map<String,Object> getStudent(@RequestParam int id){

    return studentService.getStudentById(id);
}


    // UPDATE STUDENT
    @PostMapping("/update")
    public Map<String,String> updateStudent(@RequestBody Student student){

        studentService.updateStudent(student);

        return Map.of("message","Student updated successfully");
    }


    // DELETE STUDENT
    @PostMapping("/delete")
    public Map<String,String> deleteStudent(@RequestBody Student student){

        studentService.deleteStudent(student.getId());

        return Map.of("message","Student deleted successfully");
    }

}