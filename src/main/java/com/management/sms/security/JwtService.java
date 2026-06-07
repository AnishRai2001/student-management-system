package com.management.sms.security;

import com.management.sms.dto.response.AuthResponse;
import com.management.sms.entity.Admin;
import com.management.sms.entity.Student;
import com.management.sms.exception.BadRequestException;
import com.management.sms.repository.AdminRepository;
import com.management.sms.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class JwtService {

    @Autowired
    private AdminRepository adminRepo;

    @Autowired
    private StudentRepository stuRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwtUtils;

    public AuthResponse loginAdmin(String username, String password) {
        Admin admin = adminRepo.findByUsername(username)
                .orElseThrow(() -> new BadRequestException("Wrong username or password!"));

        if (!passwordEncoder.matches(password, admin.getPwd())) {
            throw new BadRequestException("Wrong username or password!");
        }

        String token = jwtUtils.createToken(username, "ROLE_ADMIN");
        return new AuthResponse(token, "ADMIN", username);
    }

    public AuthResponse loginStudent(String stuCode, LocalDate dob) {
        Student stu = stuRepo.findByStuCodeAndDob(stuCode, dob)
                .orElseThrow(() -> new BadRequestException("Invalid student code or date of birth!"));

        String token = jwtUtils.createToken(stuCode, "ROLE_STUDENT");
        return new AuthResponse(token, "STUDENT", stu.getStuCode());
    }
}
