package com.collegeMangementSystem.collegeMangementSystem.Service;

import com.collegeMangementSystem.collegeMangementSystem.DTO.TeacherDto.TeacherRequest;
import com.collegeMangementSystem.collegeMangementSystem.DTO.TeacherDto.TeacherResponsed;
import com.collegeMangementSystem.collegeMangementSystem.Entity.College;
import com.collegeMangementSystem.collegeMangementSystem.Entity.Department;
import com.collegeMangementSystem.collegeMangementSystem.Entity.Teacher;
import com.collegeMangementSystem.collegeMangementSystem.Repository.DepartmentRepository;
import com.collegeMangementSystem.collegeMangementSystem.Repository.TeacherRepsitory;
import jakarta.persistence.Id;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
public class TeacherService {
    @Autowired
    private TeacherRepsitory teacherRepsitory;

    @Autowired
    private DepartmentRepository departmentRepository;

    public Teacher addTeacher(Teacher teacher, Long id) {
        return teacherRepsitory.save(teacher);
    }
//
//    public Teacher addTeacher(Teacher teacher, Long id) {
//        Department department=departmentRepository.findById(id).get();
//        teacher.setDepartment(department);
//        return teacherRepsitory.save(teacher);
//    }

    public List<Teacher> AllTeacher() {
        return teacherRepsitory.findAll();
    }


    public String deleteTeacher(Long id) {
        teacherRepsitory.deleteById(id);
        return "Teacher Id"+"is deleted";
    }

    public Teacher updateTeacher(Long id, Teacher teacher) {
        Teacher teacher1=teacherRepsitory.findById(id).orElseThrow(()->new RuntimeException("teacher id is not prsent"));
        teacher1.setName(teacher.getName());
        teacher1.setDescription(teacher.getDescription());
        return teacherRepsitory.save(teacher1);
    }

    public Teacher getTeacherId(Long id) {
        return teacherRepsitory.findById(id).orElseThrow(()->new RuntimeException("teacher id is not prsent"));
    }

    public Teacher createTeacher(TeacherRequest teacherRequest) {
        Teacher teacher=new Teacher();
        teacher.setName(teacherRequest.getName());
        teacher.setDescription(teacherRequest.getDescription());
        return teacherRepsitory.save(teacher);

    }

    public List<TeacherResponsed> getAllTeacher() {
        List<Teacher> teachers = teacherRepsitory.findAll();

        return teachers.stream() .map(teacher -> {

                    TeacherResponsed teacherResponsed = new TeacherResponsed();
                    teacherResponsed.setName(teacher.getName());
                    teacherResponsed.setDescription(teacher.getDescription());
                    return teacherResponsed;
        })
                .toList();
    }
    public Teacher updateTeacher(Long id){
        Teacher teacher1=teacherRepsitory.findById(id).orElseThrow(()->new RuntimeException("teacher id is not prsent"));
        teacher1.setId(teacher1.getId());
        teacher1.setName(teacher1.getName());
        teacher1.setDescription(teacher1.getDescription());
        return teacherRepsitory.save(teacher1);
    }





}
