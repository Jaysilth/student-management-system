package com.example.studentApiJay.controller;

import com.example.studentApiJay.model.Student;
import com.example.studentApiJay.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService service;


        @PostMapping
        public Student addStudent(@RequestBody Student student){
            return service.saveStudent(student);
        }

        @GetMapping
        public List<Student> getStudents(){
            return service.getAllStudents();
        }

        @GetMapping("/{id}")
        public Student getStudent(@PathVariable Long id){
            return service.getStudentById(id);
        }

        @DeleteMapping("/{id}")
        public void deleteStudent(@PathVariable Long id){
            service.deleteStudent(id);
        }
    }


