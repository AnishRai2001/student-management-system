package com.management.sms.controller;

import com.management.sms.dto.request.CourseRequest;
import com.management.sms.dto.request.StudentRequest;
import com.management.sms.dto.response.ApiResponse;
import com.management.sms.dto.response.CourseResponse;
import com.management.sms.dto.response.StudentResponse;
import com.management.sms.service.CourseService;
import com.management.sms.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private CourseService courseService;

    // ── Students ──────────────────────────────────────────

    @PostMapping("/students")
    public ResponseEntity<ApiResponse<StudentResponse>> admitStudent(@Valid @RequestBody StudentRequest req) {
        StudentResponse response = studentService.addStudent(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Student admitted!", response));
    }

    @GetMapping("/students")
    public ResponseEntity<ApiResponse<List<StudentResponse>>> getAllStudents() {
        return ResponseEntity.ok(ApiResponse.ok("All students fetched!", studentService.getAll()));
    }

    @GetMapping("/students/{stuId}")
    public ResponseEntity<ApiResponse<StudentResponse>> getStudent(@PathVariable Long stuId) {
        return ResponseEntity.ok(ApiResponse.ok("Student found!", studentService.getByStuId(stuId)));
    }

    @GetMapping("/students/search")
    public ResponseEntity<ApiResponse<List<StudentResponse>>> searchStudents(@RequestParam String name) {
        return ResponseEntity.ok(ApiResponse.ok("Results found!", studentService.searchByName(name)));
    }

    @GetMapping("/students/by-course/{courseId}")
    public ResponseEntity<ApiResponse<List<StudentResponse>>> studentsByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(ApiResponse.ok("Students fetched!", studentService.getByCourseId(courseId)));
    }

    // ── Courses ───────────────────────────────────────────

    @PostMapping("/courses")
    public ResponseEntity<ApiResponse<CourseResponse>> createCourse(@Valid @RequestBody CourseRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Course created!", courseService.addCourse(req)));
    }

    @GetMapping("/courses")
    public ResponseEntity<ApiResponse<List<CourseResponse>>> getAllCourses() {
        return ResponseEntity.ok(ApiResponse.ok("All courses fetched!", courseService.getAll()));
    }

    @GetMapping("/courses/{courseId}")
    public ResponseEntity<ApiResponse<CourseResponse>> getCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(ApiResponse.ok("Course found!", courseService.getById(courseId)));
    }

    @PutMapping("/courses/{courseId}")
    public ResponseEntity<ApiResponse<CourseResponse>> updateCourse(@PathVariable Long courseId,
                                                                     @Valid @RequestBody CourseRequest req) {
        return ResponseEntity.ok(ApiResponse.ok("Course updated!", courseService.updateCourse(courseId, req)));
    }

    @DeleteMapping("/courses/{courseId}")
    public ResponseEntity<ApiResponse<Void>> deleteCourse(@PathVariable Long courseId) {
        courseService.deleteCourse(courseId);
        return ResponseEntity.ok(ApiResponse.ok("Course deleted!", null));
    }

    // ── Course Assignment ─────────────────────────────────

    @PostMapping("/students/{stuId}/assign/{courseId}")
    public ResponseEntity<ApiResponse<Void>> assignCourse(@PathVariable Long stuId,
                                                           @PathVariable Long courseId) {
        studentService.assignCourse(stuId, courseId);
        return ResponseEntity.ok(ApiResponse.ok("Course assigned!", null));
    }
}
