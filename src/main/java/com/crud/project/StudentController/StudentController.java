package com.crud.project.StudentController;

import com.crud.project.model.student;
import com.crud.project.studentRep.StudentRep;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    StudentRep rep;

    @GetMapping("/stud1")
        public List<student>getAllStudents (){
    List<student> list=rep.findAll();
    return list;
    }
    @GetMapping("/stud1/{id}")
    public student getStudentById(@PathVariable int id){
        student s1= rep.findById(id).get();
        return s1;
    }
    @PostMapping("/create")
    public void createstudent(@RequestBody student s2){
        rep.save(s2);
    }
}
