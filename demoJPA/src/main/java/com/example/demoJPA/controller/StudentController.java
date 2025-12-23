package com.example.demoJPA.controller;

import com.example.demoJPA.model.Student;
import com.example.demoJPA.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class StudentController {

    @Autowired
    StudentService s;//new StudentService()

    @GetMapping("Students")
    public List<Student> getAllStudent(){
        return s.getAllStudents();
    }

    @PostMapping("Students")
    public  String addStudent(@RequestBody Student stu){
        s.addStudents(stu);
        return "added";
    }
    @GetMapping("Students/{rno}")
    public Optional<Student> getStudentByRno(@PathVariable("rno") int rno){
        return s.getStudentsByRno(rno);
    }

    @PutMapping("Students")
    public String updateString(@RequestBody Student stu){
        s.updateStudent(stu);
        return "updated";
    }

    @DeleteMapping("Students/{rno}")
    public String deleteStudent(@PathVariable int rno){
        s.deleteStudents(rno);
        return "Deleted";
    }
    @DeleteMapping("/Students/clear")
    public String deleteAllStudent(){
        s.deleteAllStudent();
        return "All Students Are Deleted";
    }
    @GetMapping("/Students/tech/{tech}")
    public List<Student> getStudentBytech(@PathVariable("tech") String str) {
        return s.getStudentBytech(str);
    }

    @PostMapping("Students/filter")
    public List<Student> getStudentBygenderandtech(@Param("gender") String gender, @Param("tech") String tech){
        return s.getStudentBygenderandtech(gender,tech);
    }

}
