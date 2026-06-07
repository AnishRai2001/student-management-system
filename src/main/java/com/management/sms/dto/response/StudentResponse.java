package com.management.sms.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class StudentResponse {

    private Long id;
    private String name;
    private LocalDate dob;
    private String gender;
    private String stuCode;
    private String email;
    private String mobile;
    private String fatherName;
    private String motherName;
    private LocalDateTime createdAt;
    private List<AddressResponse> addresses;
    private List<CourseResponse> courses;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate dob) { this.dob = dob; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getStuCode() { return stuCode; }
    public void setStuCode(String stuCode) { this.stuCode = stuCode; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getFatherName() { return fatherName; }
    public void setFatherName(String fatherName) { this.fatherName = fatherName; }

    public String getMotherName() { return motherName; }
    public void setMotherName(String motherName) { this.motherName = motherName; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public List<AddressResponse> getAddresses() { return addresses; }
    public void setAddresses(List<AddressResponse> addresses) { this.addresses = addresses; }

    public List<CourseResponse> getCourses() { return courses; }
    public void setCourses(List<CourseResponse> courses) { this.courses = courses; }
}
