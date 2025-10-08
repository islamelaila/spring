package com.spring.boot.controller;

import com.spring.boot.dto.TeacherDto;
import com.spring.boot.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teacher")
public class TeacherController {

    private final TeacherService teacherService;

    @Autowired
    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }


    @GetMapping("/all")
    public List<TeacherDto> getTeachers() {
        return teacherService.getAllTeachers();
    }

    @GetMapping("/{id}")
    public TeacherDto getTeacher(@PathVariable long id) {
        return teacherService.getTeacherById(id);
    }


    @PostMapping("/save")
    public TeacherDto saveTeacher(@RequestBody TeacherDto teacherDto) {
        return teacherService.saveTeacher(teacherDto);
    }


    @PutMapping("/update")
    public TeacherDto updateTeacher(@RequestBody TeacherDto teacherDto) {
        return teacherService.updateTeacher(teacherDto);
    }


    @DeleteMapping("/{id}")
    public void deleteTeacher(@PathVariable long id) {
        teacherService.deleteTeacher(id);
    }


    @GetMapping("/username/{username}")
    public TeacherDto getTeacherByUsername(@PathVariable String username) {
        return teacherService.getTeacherByUsername(username);
    }
}
