package com.example.demo.repositories;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.demo.config.StudentSqlProperties;
import com.example.demo.entities.Student;

import java.util.*;

@Repository
public class StudentRepository {

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Autowired
    StudentSqlProperties sqlProperties;

    // ADD STUDENT
    public void saveStudent(Student student){

        jdbcTemplate.update(sqlProperties.getInsert(),
                student.getId(),
                student.getName(),
                student.getEmail());
    }

    // GET ALL STUDENTS
    public List<Map<String,Object>> getStudents(){

        return jdbcTemplate.queryForList(sqlProperties.getGetAll());
    }

    // GET ONE STUDENT
    public Map<String,Object> getStudentById(int id){

        return jdbcTemplate.queryForMap(sqlProperties.getGetById(), id);
    }

    // UPDATE STUDENT
    public void updateStudent(Student student){

        jdbcTemplate.update(sqlProperties.getUpdate(),
                student.getName(),
                student.getEmail(),
                student.getId());
    }

    // DELETE STUDENT
    public void deleteStudent(int id){

        jdbcTemplate.update(sqlProperties.getDelete(), id);
    }

}