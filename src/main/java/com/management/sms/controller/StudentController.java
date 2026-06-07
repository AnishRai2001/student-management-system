package com.management.sms.controller;

import com.management.sms.dto.request.StudentProfileUpdateRequest;
import com.management.sms.dto.response.ApiResponse;
import com.management.sms.dto.response.CourseResponse;
import com.management.sms.dto.response.StudentResponse;
import com.management.sms.service.CourseService;
import com.management.sms.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import com.management.sms.exception.BadRequestException;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private CourseService courseService;

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<StudentResponse>> getMyProfile(Authentication auth) {
        String stuCode = auth.getName();
        return ResponseEntity.ok(ApiResponse.ok("Profile fetched!", studentService.getByStuCode(stuCode)));
    }

    @PutMapping("/{stuId}/profile")
    public ResponseEntity<ApiResponse<StudentResponse>> updateProfile(@PathVariable Long stuId,
                                                                       @RequestBody StudentProfileUpdateRequest req,
                                                                       Authentication auth) {
        if(!studentService.getByStuId(stuId).getStuCode().equals(auth.getName())) {
            throw new BadRequestException("You can update only your own profile");
        }
        return ResponseEntity.ok(ApiResponse.ok("Profile updated!", studentService.updateProfile(stuId, req)));
    }

    @GetMapping("/{stuId}/courses")
    public ResponseEntity<ApiResponse<List<CourseResponse>>> getMyCourses(@PathVariable Long stuId) {
        return ResponseEntity.ok(ApiResponse.ok("Enrolled courses fetched!", courseService.getByStuId(stuId)));
    }

    @GetMapping("/courses/search")
    public ResponseEntity<ApiResponse<List<CourseResponse>>> searchCourses(@RequestParam String name) {
        return ResponseEntity.ok(ApiResponse.ok("Results found!", courseService.searchByName(name)));
    }

    @GetMapping("/courses/search/topic")
    public ResponseEntity<ApiResponse<List<CourseResponse>>> searchByTopic(@RequestParam String topic) {
        return ResponseEntity.ok(ApiResponse.ok("Results found!", courseService.searchByTopic(topic)));
    }

    @DeleteMapping("/{stuId}/leave/{courseId}")
    public ResponseEntity<ApiResponse<Void>> leaveCourse(@PathVariable Long stuId,
                                                          @PathVariable Long courseId) {
        studentService.leaveCourse(stuId, courseId);
        return ResponseEntity.ok(ApiResponse.ok("Left course successfully!", null));
    }
}
