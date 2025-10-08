package com.spring.boot.repo;

import com.spring.boot.model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TeacherRepo extends JpaRepository<Teacher, Long> {


//    @Query(value = "SELECT t FROM Teacher t WHERE t.username =:username")
    Optional<Teacher> findByUsername(String username);
}
