package com.management.sms.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class StudentLoginRequest {

    @NotBlank(message = "Student code can't be empty")
    private String stuCode;

    @NotNull(message = "Date of birth is needed")
    private LocalDate dob;

    public String getStuCode() { return stuCode; }
    public void setStuCode(String stuCode) { this.stuCode = stuCode; }

    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate dob) { this.dob = dob; }
}
