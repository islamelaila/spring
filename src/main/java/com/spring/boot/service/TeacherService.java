package com.spring.boot.service;
import com.spring.boot.dto.TeacherDto;
import java.util.List;

public interface TeacherService {

    List<TeacherDto> getAllTeachers();

    TeacherDto getTeacherById(Long id);

    TeacherDto saveTeacher(TeacherDto teacherDto);

    TeacherDto updateTeacher( TeacherDto teacherDto);

    void deleteTeacher(long id);

    TeacherDto getTeacherByUsername(String username);



}
