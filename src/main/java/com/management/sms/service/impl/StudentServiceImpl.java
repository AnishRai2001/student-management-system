package com.management.sms.service.impl;

import com.management.sms.dto.request.AddressRequest;
import com.management.sms.dto.request.StudentProfileUpdateRequest;
import com.management.sms.dto.request.StudentRequest;
import com.management.sms.dto.response.AddressResponse;
import com.management.sms.dto.response.CourseResponse;
import com.management.sms.dto.response.StudentResponse;
import com.management.sms.entity.Address;
import com.management.sms.entity.Course;
import com.management.sms.entity.Student;
import com.management.sms.exception.BadRequestException;
import com.management.sms.exception.DuplicateResourceException;
import com.management.sms.exception.ResourceNotFoundException;
import com.management.sms.repository.CourseRepository;
import com.management.sms.repository.StudentRepository;
import com.management.sms.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository stuRepo;

    @Autowired
    private CourseRepository courseRepo;

    @Override
    @Transactional
    public StudentResponse addStudent(StudentRequest req) {
        if (stuRepo.existsByStuCode(req.getStuCode())) {
            throw new DuplicateResourceException("Student code already taken!");
        }

        Student stu = new Student();
        stu.setName(req.getName());
        stu.setDob(req.getDob());
        stu.setGender(req.getGender());
        stu.setStuCode(req.getStuCode());
        stu.setEmail(req.getEmail());
        stu.setMobile(req.getMobile());
        stu.setFatherName(req.getFatherName());
        stu.setMotherName(req.getMotherName());

        if (req.getAddresses() != null) {
            for (AddressRequest addrReq : req.getAddresses()) {
                stu.getAddresses().add(buildAddress(addrReq, stu));
            }
        }

        return toResponse(stuRepo.save(stu));
    }

    @Override
    public StudentResponse getByStuId(Long stuId) {
        return toResponse(fetchStu(stuId));
    }

    @Override
    public StudentResponse getByStuCode(String stuCode) {
        Student stu = stuRepo.findByStuCode(stuCode)
                .orElseThrow(() -> new ResourceNotFoundException("No student found!"));
        return toResponse(stu);
    }

    @Override
    public List<StudentResponse> getAll() {
        List<StudentResponse> result = new ArrayList<>();
        for (Student stu : stuRepo.findAll()) {
            result.add(toResponse(stu));
        }
        return result;
    }

    @Override
    public List<StudentResponse> searchByName(String name) {
        List<StudentResponse> result = new ArrayList<>();
        for (Student stu : stuRepo.findByNameContainingIgnoreCase(name)) {
            result.add(toResponse(stu));
        }
        return result;
    }

    @Override
    public List<StudentResponse> getByCourseId(Long courseId) {
        List<StudentResponse> result = new ArrayList<>();
        for (Student stu : stuRepo.findAllByCourseId(courseId)) {
            result.add(toResponse(stu));
        }
        return result;
    }

    @Override
    @Transactional
    public StudentResponse updateProfile(Long stuId, StudentProfileUpdateRequest req) {
        Student stu = fetchStu(stuId);

        if (req.getEmail() != null)      stu.setEmail(req.getEmail());
        if (req.getMobile() != null)     stu.setMobile(req.getMobile());
        if (req.getFatherName() != null) stu.setFatherName(req.getFatherName());
        if (req.getMotherName() != null) stu.setMotherName(req.getMotherName());

        if (req.getAddresses() != null && !req.getAddresses().isEmpty()) {
            stu.getAddresses().clear();
            for (AddressRequest addrReq : req.getAddresses()) {
                stu.getAddresses().add(buildAddress(addrReq, stu));
            }
        }

        return toResponse(stuRepo.save(stu));
    }

    @Override
    @Transactional
    public void assignCourse(Long stuId, Long courseId) {
        Student stu = fetchStu(stuId);
        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("No course found!"));

        if (stu.getCourses().contains(course)) {
            throw new BadRequestException("Student already enrolled in this course!");
        }

        stu.getCourses().add(course);
        stuRepo.save(stu);
    }

    @Override
    @Transactional
    public void leaveCourse(Long stuId, Long courseId) {
        Student stu = fetchStu(stuId);
        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("No course found!"));

        if (!stu.getCourses().contains(course)) {
            throw new BadRequestException("Student is not enrolled in this course!");
        }

        stu.getCourses().remove(course);
        stuRepo.save(stu);
    }

    private Student fetchStu(Long stuId) {
        return stuRepo.findById(stuId)
                .orElseThrow(() -> new ResourceNotFoundException("No student found!"));
    }

    private Address buildAddress(AddressRequest addrReq, Student stu) {
        Address addr = new Address();
        addr.setAddrType(addrReq.getAddrType());
        addr.setStreet(addrReq.getStreet());
        addr.setCity(addrReq.getCity());
        addr.setState(addrReq.getState());
        addr.setPin(addrReq.getPin());
        addr.setCountry(addrReq.getCountry());
        addr.setStudent(stu);
        return addr;
    }

    private StudentResponse toResponse(Student stu) {
        StudentResponse response = new StudentResponse();
        response.setId(stu.getId());
        response.setName(stu.getName());
        response.setDob(stu.getDob());
        response.setGender(stu.getGender());
        response.setStuCode(stu.getStuCode());
        response.setEmail(stu.getEmail());
        response.setMobile(stu.getMobile());
        response.setFatherName(stu.getFatherName());
        response.setMotherName(stu.getMotherName());
        response.setCreatedAt(stu.getCreatedAt());

        List<AddressResponse> addrList = new ArrayList<>();
        for (Address addr : stu.getAddresses()) {
            AddressResponse addrResp = new AddressResponse();
            addrResp.setId(addr.getId());
            addrResp.setAddrType(addr.getAddrType());
            addrResp.setStreet(addr.getStreet());
            addrResp.setCity(addr.getCity());
            addrResp.setState(addr.getState());
            addrResp.setPin(addr.getPin());
            addrResp.setCountry(addr.getCountry());
            addrList.add(addrResp);
        }
        response.setAddresses(addrList);

        List<CourseResponse> courseList = new ArrayList<>();
        for (Course c : stu.getCourses()) {
            CourseResponse cr = new CourseResponse();
            cr.setId(c.getId());
            cr.setName(c.getName());
            cr.setDescription(c.getDescription());
            cr.setCourseType(c.getCourseType());
            cr.setDuration(c.getDuration());
            cr.setTopics(c.getTopics());
            cr.setTotalStudents(c.getStudents().size());
            courseList.add(cr);
        }
        response.setCourses(courseList);

        return response;
    }
}
