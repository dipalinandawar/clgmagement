package com.collegeMangementSystem.collegeMangementSystem.Controller;

import com.collegeMangementSystem.collegeMangementSystem.DTO.CollegeDto.CollegeResponsed;
import com.collegeMangementSystem.collegeMangementSystem.DTO.TeacherDto.TeacherDepartmentResponsed;
import com.collegeMangementSystem.collegeMangementSystem.DTO.TeacherDto.TeacherRequest;
import com.collegeMangementSystem.collegeMangementSystem.DTO.TeacherDto.TeacherResponsed;
import com.collegeMangementSystem.collegeMangementSystem.Entity.Teacher;
import com.collegeMangementSystem.collegeMangementSystem.Service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teacher")
public class TeacherController {

    private final TeacherService service;

    public TeacherController(TeacherService service) {
        this.service = service;
    }
    @Autowired
    private TeacherService teacherService;

    @PostMapping("/add")
    public Teacher addTeacher(@RequestBody Teacher teacher ,@PathVariable Long id){
        return teacherService.addTeacher(teacher,id);
    }

    @PostMapping("/addTeacher")
    public ResponseEntity<TeacherResponsed>createTeacher(@RequestBody TeacherRequest teacherRequest){
        Teacher teacher=teacherService.createTeacher(teacherRequest);
        TeacherResponsed teacherResponsed=new TeacherResponsed();
        teacherResponsed.setId(teacher.getId());
        teacherResponsed.setName(teacher.getName());
        teacherResponsed.setDescription(teacher.getDescription());
        return ResponseEntity.status(HttpStatus.CREATED).body(teacherResponsed);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Teacher>>AllTeacher(){
        List<Teacher>allteacher=teacherService.AllTeacher();
        return ResponseEntity.status(HttpStatus.OK).body(allteacher);
    }
    
    @GetMapping("/getAll")
    public ResponseEntity<List<TeacherResponsed>> getAllTeacher() {
        List<TeacherResponsed> Responens = teacherService.getAllTeacher();
        return ResponseEntity.ok(Responens);
    }
    @GetMapping("/getteacherid/{id}")
    public Teacher getTeacherById(@PathVariable Long id){
        return teacherService.getTeacherId(id);
    }

//    @DeleteMapping("/deleteTeacher/{id}")
//    public String deleteTeacher(@PathVariable Long id){
//    return teacherService.deleteTeacher(id);
//    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTeacherById(@PathVariable Long id){
     TeacherResponsed responses=new TeacherResponsed();
     return ResponseEntity.ok(responses);
    }

//    @PutMapping("/updateTeacher/{id}")
//   public Teacher updateTeacher(@PathVariable Long id,@RequestBody Teacher teacher) {
//        return teacherService.updateTeacher(id, teacher);
//    }


}
