package com.management.sms.service;

import com.management.sms.dto.request.CourseRequest;
import com.management.sms.dto.response.CourseResponse;

import java.util.List;

public interface CourseService {

    CourseResponse addCourse(CourseRequest req);

    CourseResponse getById(Long courseId);

    List<CourseResponse> getAll();

    List<CourseResponse> searchByName(String name);

    List<CourseResponse> searchByTopic(String topic);

    List<CourseResponse> getByStuId(Long stuId);

    CourseResponse updateCourse(Long courseId, CourseRequest req);

    void deleteCourse(Long courseId);
}
