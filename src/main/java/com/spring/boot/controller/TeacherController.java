package com.spring.boot.controller;
import com.spring.boot.dto.TeacherDto;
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
    public List<TeacherDto> getTeachers() {
        return teacherService.getAllTeachers();
    }

    @GetMapping("/teacher/{id}")
    public TeacherDto getTeacher(@PathVariable long id) {
        return  teacherService.getTeacherById(id);
    }



    @PostMapping("/teacher/save")
    public TeacherDto saveTeacher(@RequestBody TeacherDto teacherDto) {
        return teacherService.saveTeacher(teacherDto);
    }



    @PutMapping("/teacher/update")
    public TeacherDto updateTeacher(@RequestBody TeacherDto teacherDto) {
        return teacherService.updateTeacher(teacherDto);
    }

    @DeleteMapping("/teacher/{id}")
    public void deleteTeacher(@PathVariable long id) {
        teacherService.deleteTeacher(id);
    }


    @GetMapping("/teacher/username/{username}")
    public TeacherDto getTeacherByUsername(@PathVariable String username) {
        return teacherService.getTeacherByUsername(username);
    }
}
