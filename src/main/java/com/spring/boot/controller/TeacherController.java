package com.spring.boot.controller;
import com.spring.boot.model.Teacher;
import com.spring.boot.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TeacherController {


    private TeacherService teacherService;

    @Autowired
    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @GetMapping("/teachers")
    public List<Teacher> getTeacher() {
        return teacherService.getAllTeachers();
    }

    @GetMapping("/teacher/{id}")
    public Teacher getTeacher(@PathVariable long id) {
        return  teacherService.getTeacherById(id);
    }

    @PostMapping("/teacher/save")
    public Teacher saveTeacher(@RequestBody Teacher teacher) {
        return teacherService.saveTeacher(teacher);
    }



    @PutMapping("/teacher/update")
    public Teacher updateTeacher(@RequestBody Teacher teacher) {
        return teacherService.updateTeacher(teacher);
    }

    @DeleteMapping("/teacher/{id}")
    public void deleteTeacher(@PathVariable long id) {
        teacherService.deleteTeacher(id);
    }
}
