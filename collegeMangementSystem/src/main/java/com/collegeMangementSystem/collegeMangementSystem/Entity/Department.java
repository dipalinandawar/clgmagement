package com.collegeMangementSystem.collegeMangementSystem.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Department {
   @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String Departmentname;
    private String Departmentcode;

    @ManyToOne
    @JoinColumn(name = "college_id")
    @JsonIgnore
    private College college;


    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    private List<Teacher> teachers;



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
   public College getCollege() {
        return college;
 }

    public void setCollege(College college) {
        this.college = college;
    }

    public List<Teacher> getTeachers() {
        return teachers;
    }

    public void setTeachers(List<Teacher> teachers) {
        this.teachers = teachers;
    }
}
