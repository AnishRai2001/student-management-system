package com.management.sms.dto.request;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import java.util.List;

public class StudentProfileUpdateRequest {

    @Email(message="Invalid email format")
    private String email;

    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile must be 10 digits")
    private String mobile;

    @Size(min = 2, max = 100)
    private String fatherName;
    @Size(min = 2, max = 100)
    private String motherName;
    private List<AddressRequest> addresses;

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
