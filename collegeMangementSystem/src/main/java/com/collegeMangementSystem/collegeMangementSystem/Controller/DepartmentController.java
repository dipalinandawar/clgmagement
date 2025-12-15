package com.collegeMangementSystem.collegeMangementSystem.Controller;

import com.collegeMangementSystem.collegeMangementSystem.DTO.CollegeDto.CollegeRequest;
import com.collegeMangementSystem.collegeMangementSystem.DTO.CollegeDto.CollegeResponsed;
import com.collegeMangementSystem.collegeMangementSystem.DTO.DeparmentDto.DepartmentRequest;
import com.collegeMangementSystem.collegeMangementSystem.DTO.DeparmentDto.DepartmentResponsed;
import com.collegeMangementSystem.collegeMangementSystem.DTO.DeparmentDto.DepartmentTeacherRespond;
import com.collegeMangementSystem.collegeMangementSystem.Entity.College;
import com.collegeMangementSystem.collegeMangementSystem.Entity.Department;
import com.collegeMangementSystem.collegeMangementSystem.Service.CollegeService;
import com.collegeMangementSystem.collegeMangementSystem.Service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

//import java.util.List;
//
//@RestController
//@RequestMapping("/api/department")
//public class DepartmentController {
//
//    @Autowired
//    private DepartmentService departmentService;
//
//    @PostMapping("/add/{id}")
//    public Department addDepartment(@RequestBody  Department department, @PathVariable Long id) {
//        return departmentService.addDepartment(department,id);
//    }
//
//  @PostMapping("/addDepartment")
//   public ResponseEntity<DepartmentResponsed>createDeparment(@RequestBody DepartmentRequest departmentRequest) {
//        Department department=departmentService.createDepartment(departmentRequest);
//        DepartmentResponsed departmentResponsed=new DepartmentResponsed();
//        departmentResponsed.setId(department.getId());
//        departmentResponsed.setDepartmentname(department.getDepartmentname());
//        departmentResponsed.setDepartmentcode(department.getDepartmentcode());
//        return ResponseEntity.status(HttpStatus.CREATED).body(departmentResponsed);
//  }
//
//    @GetMapping("/all")
//    public ResponseEntity<List<College>>getAllCollege(){List<College>allCollege= CollegeService.AllCollege();
//return ResponseEntity.status(HttpStatus.OK).body(allCollege);
//}
//   @DeleteMapping("/deleteDeparment/{id}")
//    public String deleteDeparment(@PathVariable Long id){
//        return departmentService.deleteDeparment(id);
//   }
//
////   @PutMapping("/updateDeparment/{id}")
////    public Department updateDepartment(@PathVariable Long id,@RequestBody Department department){
////        return departmentService.updateDeparment(id,department);
////   }
//
//   @GetMapping("/getdeparment/{id}")
//    public Department getDepartmentById(@PathVariable Long id){
//        return departmentService.getDeparmentId(id);
//   }
//}
import java.util.List;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private CollegeService collegeService;   // FIXED

    @PostMapping("/add/{id}")
    public Department addDepartment(@RequestBody Department department, @PathVariable Long id) {
        return departmentService.addDepartment(department, id);
    }

    @PostMapping("/addDepartment")
    public ResponseEntity<DepartmentResponsed> createDeparment(@RequestBody DepartmentRequest departmentRequest) {

        Department department = departmentService.createDepartment(departmentRequest);

        DepartmentResponsed departmentResponsed = new DepartmentResponsed();
        departmentResponsed.setId(department.getId());
        departmentResponsed.setDepartmentname(department.getDepartmentname());
        departmentResponsed.setDepartmentcode(department.getDepartmentcode());

        return ResponseEntity.status(HttpStatus.CREATED).body(departmentResponsed);
    }

    //    @GetMapping("/all")
//    public ResponseEntity<List<College>> getAllCollege() {
//        List<College> allCollege = collegeService.AllCollege();   // FIXED
//        return ResponseEntity.status(HttpStatus.OK).body(allCollege);
//    }
    @GetMapping("/getdeparment/{id}")
    public Department getDepartmentById(@PathVariable Long id) {
        return departmentService.getDeparmentId(id);
    }

    @DeleteMapping("/upadteDepartment/{id}")
    public String deleteDepartmentById(@PathVariable Long id) {
        return departmentService.deleteDeparment(id);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<DepartmentResponsed> deleteDepartment(@PathVariable Long id) {
        DepartmentResponsed response = new DepartmentResponsed();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/updateDepartment/{id}")
    public Department updateDepartment(@PathVariable Long id, @RequestBody DepartmentRequest departmentRequest) {
        return departmentService.updateDepartment(id, departmentRequest);
    }

//
//    @PutMapping("/update/{id}")
//   public ResponseEntity<DepartmentTeacherRespond> updatedepartment(@PathVariable Long id, @RequestBody DepartmentRequest departmentRequest){
//    DepartmentTeacherRespond updateDepartment =departmentService.updateId(id, departmentRequest);
//    return ResponseEntity.ok(updateDepartment);
//    }

  }