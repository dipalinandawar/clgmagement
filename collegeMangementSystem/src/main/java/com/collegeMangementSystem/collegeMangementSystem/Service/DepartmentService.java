package com.collegeMangementSystem.collegeMangementSystem.Service;

import com.collegeMangementSystem.collegeMangementSystem.DTO.CollegeDto.CollegeDeparmentResponsed;
import com.collegeMangementSystem.collegeMangementSystem.DTO.CollegeDto.CollegeRequest;
import com.collegeMangementSystem.collegeMangementSystem.DTO.CollegeDto.CollegeResponsed;
import com.collegeMangementSystem.collegeMangementSystem.DTO.DeparmentDto.DepartmentRequest;
import com.collegeMangementSystem.collegeMangementSystem.DTO.DeparmentDto.DepartmentResponsed;
import com.collegeMangementSystem.collegeMangementSystem.DTO.DeparmentDto.DepartmentTeacherRespond;
import com.collegeMangementSystem.collegeMangementSystem.Entity.College;
import com.collegeMangementSystem.collegeMangementSystem.Entity.Department;
import com.collegeMangementSystem.collegeMangementSystem.Repository.CollegeRepository;
import com.collegeMangementSystem.collegeMangementSystem.Repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private CollegeRepository collegeRepository;

    public Department addDepartment(Department department, Long id) {
        College college = collegeRepository.findById(id).orElseThrow(() -> new RuntimeException("Department Not Found"));
        department.setCollege(college);
        return departmentRepository.save(department);
    }

    public List<Department> AllDeparment() {
        return departmentRepository.findAll();
    }

    public String deleteDeparment(Long id) {
        departmentRepository.deleteById(id);
        return "Department Deleted Successfully";

    }

    public Department updateDeparment(Long id, Department department) {
        Department department1 = departmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Department Not Found"));
        department1.setId(department.getId());
        department1.setDepartmentcode(department.getDepartmentname());
        department1.setDepartmentcode(department.getDepartmentcode());
        return departmentRepository.save(department1);
    }

    public Department getDeparmentId(Long id) {
        return departmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Department Not Found"));
    }

    public Department createDepartment(DepartmentRequest departmentRequest) {
        Department department = new Department();
        department.setDepartmentname(departmentRequest.getDepartmentname());
        department.setDepartmentcode(departmentRequest.getDepartmentcode());
        return departmentRepository.save(department);
    }

    public DepartmentResponsed deleteDepartment(Long id) {
        Department department = departmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Department Not Found"));
        DepartmentResponsed response = new DepartmentResponsed();
        response.setId(department.getId());
        response.setDepartmentname(department.getDepartmentname());
        response.setDepartmentcode(department.getDepartmentcode());
        departmentRepository.delete(department);
        return response;
    }

    public Department updateDepartment(Long id, DepartmentRequest request) {
        Department department = departmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Department  Not Found"));
        department.setId(request.getId());
        department.setDepartmentname(request.getDepartmentname());
        department.setDepartmentcode(request.getDepartmentcode());
        return departmentRepository.save(department);
    }

public DepartmentResponsed updateId(Long id, DepartmentRequest departmentRequest) {
    Department department = departmentRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Department Not Found"));

    department.setDepartmentname(departmentRequest.getDepartmentname());
    department.setDepartmentcode(departmentRequest.getDepartmentcode());

    Department updateDepartment = departmentRepository.save(department);

    DepartmentResponsed responses = new DepartmentResponsed();
    responses.setId(updateDepartment.getId());
    responses.setDepartmentname(updateDepartment.getDepartmentname());
    responses.setDepartmentcode(updateDepartment.getDepartmentcode());

    return responses;
}

}


