package com.management.sms.service.impl;

import com.management.sms.dto.request.CourseRequest;
import com.management.sms.dto.response.CourseResponse;
import com.management.sms.entity.Course;
import com.management.sms.exception.ResourceNotFoundException;
import com.management.sms.repository.CourseRepository;
import com.management.sms.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository courseRepo;

    @Override
    public CourseResponse addCourse(CourseRequest req) {
        Course course = new Course();
        course.setName(req.getName());
        course.setDescription(req.getDescription());
        course.setCourseType(req.getCourseType());
        course.setDuration(req.getDuration());
        if (req.getTopics() != null) {
            course.setTopics(req.getTopics());
        }
        return toResponse(courseRepo.save(course));
    }

    @Override
    public CourseResponse getById(Long courseId) {
        return toResponse(fetchCourse(courseId));
    }

    @Override
    public List<CourseResponse> getAll() {
        List<CourseResponse> result = new ArrayList<>();
        for (Course c : courseRepo.findAll()) {
            result.add(toResponse(c));
        }
        return result;
    }

    @Override
    public List<CourseResponse> searchByName(String name) {
        List<CourseResponse> result = new ArrayList<>();
        for (Course c : courseRepo.findByNameContainingIgnoreCase(name)) {
            result.add(toResponse(c));
        }
        return result;
    }

    @Override
    public List<CourseResponse> searchByTopic(String topic) {
        List<CourseResponse> result = new ArrayList<>();
        for (Course c : courseRepo.findAllByTopic(topic)) {
            result.add(toResponse(c));
        }
        return result;
    }

    @Override
    public List<CourseResponse> getByStuId(Long stuId) {
        List<CourseResponse> result = new ArrayList<>();
        for (Course c : courseRepo.findAllByStuId(stuId)) {
            result.add(toResponse(c));
        }
        return result;
    }

    @Override
    @Transactional
    public CourseResponse updateCourse(Long courseId, CourseRequest req) {
        Course course = fetchCourse(courseId);
        course.setName(req.getName());
        course.setDescription(req.getDescription());
        course.setCourseType(req.getCourseType());
        course.setDuration(req.getDuration());
        if (req.getTopics() != null) {
            course.getTopics().clear();
            course.getTopics().addAll(req.getTopics());
        }
        return toResponse(courseRepo.save(course));
    }

    @Override
    @Transactional
    public void deleteCourse(Long courseId) {
        Course course = fetchCourse(courseId);
        for (var stu : course.getStudents()) {
            stu.getCourses().remove(course);
        }
        courseRepo.delete(course);
    }

    private Course fetchCourse(Long courseId) {
        return courseRepo.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("No course found!"));
    }

    private CourseResponse toResponse(Course c) {
        CourseResponse response = new CourseResponse();
        response.setId(c.getId());
        response.setName(c.getName());
        response.setDescription(c.getDescription());
        response.setCourseType(c.getCourseType());
        response.setDuration(c.getDuration());
        response.setTopics(c.getTopics());
        response.setTotalStudents(c.getStudents() != null ? c.getStudents().size() : 0);
        return response;
    }
}
