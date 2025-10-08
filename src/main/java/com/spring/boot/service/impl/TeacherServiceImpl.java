package com.spring.boot.service.impl;

import com.spring.boot.dto.TeacherDto;
import com.spring.boot.model.Teacher;
import com.spring.boot.repo.TeacherRepo;
import com.spring.boot.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TeacherServiceImpl implements TeacherService {

    private TeacherRepo teacherRepo;

    @Autowired
    public TeacherServiceImpl(TeacherRepo teacherRepo) {
        this.teacherRepo = teacherRepo;
    }

    @Override
    public List<TeacherDto> getAllTeachers() {
       List <Teacher> teachers = teacherRepo.findAll();
        return teachers.stream().map(teacher -> new TeacherDto(teacher.getId(), teacher.getUsername(), teacher.getPassword())).collect(Collectors.toList());
    }

    @Override
    public TeacherDto getTeacherById(Long id) {
        Optional<Teacher> teacher = teacherRepo.findById(id);
        if (teacher.isEmpty()){
            throw new RuntimeException("Teacher not exist with id : " + id );
        }

        return new TeacherDto(teacher.get().getId(), teacher.get().getUsername(), teacher.get().getPassword());

    }


    @Override
    public TeacherDto saveTeacher(TeacherDto teacherDto) {

        if (Objects.nonNull(teacherDto.getId())){
            throw new RuntimeException("can't save teacher with id, it should be null");
        }
        if (Objects.isNull(teacherDto.getUsername()) || Objects.isNull(teacherDto.getPassword())){
            throw new RuntimeException("username and password should not be null");
        }
        Optional <Teacher> teacherByUsername = teacherRepo.findByUsername(teacherDto.getUsername());
        if (teacherByUsername.isPresent()){
            throw new RuntimeException("Teacher with username " + teacherDto.getUsername() + " already exist");
        }
        Teacher teacher = teacherRepo.save(new Teacher(teacherDto.getUsername(), teacherDto.getPassword()));
        teacherDto.setId(teacher.getId());
        return teacherDto ;
    }

    @Override
    public TeacherDto updateTeacher(TeacherDto teacherDto) {
        if (Objects.isNull(teacherDto.getId())){
            throw new RuntimeException("Teacher does not exist");
        }

        Teacher teacher = teacherRepo.save(new Teacher(teacherDto.getId(), teacherDto.getUsername(), teacherDto.getPassword()));
        return teacherDto ;
    }

    @Override
    public void deleteTeacher(long id) {

       Optional<Teacher> teacher = teacherRepo.findById(id);
        if (teacher.isEmpty()){
            throw new RuntimeException("Teacher with id " + id + " not found");
        }
        teacherRepo.deleteById(id);
    }

    @Override
    public TeacherDto getTeacherByUsername(String username) {
        Optional<Teacher> teacher = teacherRepo.findByUsername(username);
        if (teacher.isEmpty()){
            throw new RuntimeException("Teacher not exist with username " + username );
        }

        return new TeacherDto(teacher.get().getId(), teacher.get().getUsername(), teacher.get().getPassword());
    }
}
