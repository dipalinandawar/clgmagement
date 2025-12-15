package com.collegeMangementSystem.collegeMangementSystem.DTO.DeparmentDto;

public class DepartmentResponsed {
    private Long id;
    private String Departmentname;

    public String getDepartmentcode() {
        return Departmentcode;
    }

    public void setDepartmentcode(String departmentcode) {
        Departmentcode = departmentcode;
    }

    public String getDepartmentname() {
        return Departmentname;
    }

    public void setDepartmentname(String departmentname) {
        Departmentname = departmentname;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    private String Departmentcode;

}
