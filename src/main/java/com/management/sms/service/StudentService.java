package com.management.sms.service;

import com.management.sms.dto.request.StudentProfileUpdateRequest;
import com.management.sms.dto.request.StudentRequest;
import com.management.sms.dto.response.StudentResponse;

import java.util.List;

public interface StudentService {

    StudentResponse addStudent(StudentRequest req);

    StudentResponse getByStuId(Long stuId);

    StudentResponse getByStuCode(String stuCode);

    List<StudentResponse> getAll();

    List<StudentResponse> searchByName(String name);

    List<StudentResponse> getByCourseId(Long courseId);

    StudentResponse updateProfile(Long stuId, StudentProfileUpdateRequest req);

    void assignCourse(Long stuId, Long courseId);

    void leaveCourse(Long stuId, Long courseId);
}
