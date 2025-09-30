package com.spring.boot.service;

import com.spring.boot.model.Teacher;
import java.util.List;

public interface TeacherService {

    List<Teacher> getAllTeachers();

    Teacher getTeacherById(Long id);

    Teacher saveTeacher(Teacher teacher);

    Teacher updateTeacher( Teacher teacher);

    void deleteTeacher(long id);
}
