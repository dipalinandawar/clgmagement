package com.collegeMangementSystem.collegeMangementSystem.DTO.DeparmentDto;

public class DepartmentTeacherRespond {
    private Long id;
    private String Departmentname;
    private String Departmentcode;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDepartmentname() {
        return Departmentname;
    }

    public void setDepartmentname(String departmentname) {
        Departmentname = departmentname;
    }

    public String getDepartmentcode() {
        return Departmentcode;
    }

    public void setDepartmentcode(String departmentcode) {
        Departmentcode = departmentcode;
    }
}
