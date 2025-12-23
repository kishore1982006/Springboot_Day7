package com.example.demoJPA.service;

import com.example.demoJPA.model.Student;
import com.example.demoJPA.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    StudentRepository sr;
    public List<Student> getAllStudents() {
        return sr.findAll();
    }

    public void addStudents(Student stu){
        sr.save(stu);
//       sr.delete();
    }
    public Optional<Student> getStudentsByRno(int rno){
        return sr.findById(rno);
    }

    public void updateStudent(Student stu) {
        sr.save(stu);
    }

    public void deleteStudents(int rno) {
        sr.deleteById(rno);
    }

    public void deleteAllStudent() {
        sr.deleteAll();
    }

    public List<Student> getStudentBytech(String str) {
        return sr.findBytech(str);
    }

    public List<Student> getStudentBygenderandtech(String gender, String tech) {
        return sr.findBygenderandtech(gender,tech);
    }
}
