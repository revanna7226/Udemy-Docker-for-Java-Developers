package com.telusko.student_app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentRepo repo;

    @RequestMapping("/students")
    public List<Student> getStudents(){
//        return List.of(
//                new Student(1, "Ranga", 21),
//                new Student(1, "Ravi", 22),
//                new Student(1, "Satish", 23)
//        );
        return repo.findAll();

    }

    @GetMapping("/add")
    public String addStudent(){
        Student student = new Student();
        student.setName("New Student");
        student.setAge(18);
        repo.save(student);
        return "Added Student with id : "+student.getId();
    }
}
