package com.management.sms.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.List;

public class StudentRequest {

    @NotBlank(message = "Name can't be empty")
    private String name;

    @NotNull(message = "Date of birth is needed")
    private LocalDate dob;

    @NotBlank(message = "Gender can't be empty")
    private String gender;

    @NotBlank(message = "Student code can't be empty")
    private String stuCode;

    @Email(message = "Invalid email format")
    private String email;

    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile must be 10 digits")
    private String mobile;

    @NotBlank(message = "Father name can't be empty")
    @Size(min = 2, max = 100)
    private String fatherName;

    @NotBlank(message = "Mother name can't be empty")
    @Size(min = 2, max = 100)
    private String motherName;
    private List<AddressRequest> addresses;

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

    public List<AddressRequest> getAddresses() { return addresses; }
    public void setAddresses(List<AddressRequest> addresses) { this.addresses = addresses; }
}
