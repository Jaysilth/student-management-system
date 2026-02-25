package com.example.studentApiJay.service;

import com.example.studentApiJay.exception.StudentNotFoundException;
import com.example.studentApiJay.model.Student;
import com.example.studentApiJay.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepo repo;


    // getting a list of students
    public List<Student> getAllStudents(){
        return repo.findAll();
    }

    // finding a student by their id
    public Student getStudentById(Long id){
        return repo.findById(id)
                .orElseThrow(() -> new StudentNotFoundException( "Student not found"));
    }

    // removing a student from the db
    public void deleteStudent(Long id){
        repo.deleteById(id);
    }

    public Student saveStudent(Student student) {
        return repo.save(student);
    }
}



