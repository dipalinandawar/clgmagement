package com.collegeMangementSystem.collegeMangementSystem.Repository;

import com.collegeMangementSystem.collegeMangementSystem.Entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepsitory extends JpaRepository<Teacher, Long> {
    Long Id(Long id);
}
