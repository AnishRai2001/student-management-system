package com.management.sms.service;

import com.management.sms.dto.request.StudentRequest;
import com.management.sms.dto.response.StudentResponse;
import com.management.sms.entity.Student;
import com.management.sms.exception.DuplicateResourceException;
import com.management.sms.exception.ResourceNotFoundException;
import com.management.sms.repository.CourseRepository;
import com.management.sms.repository.StudentRepository;
import com.management.sms.service.impl.StudentServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StudentServiceImplTest {

    @Mock
    private StudentRepository stuRepo;

    @Mock
    private CourseRepository courseRepo;

    @InjectMocks
    private StudentServiceImpl studentService;

    private Student mockStu;
    private StudentRequest mockReq;

    @BeforeEach
    void setup() {
        mockStu = new Student();
        mockStu.setId(1L);
        mockStu.setName("Ravi Kumar");
        mockStu.setStuCode("STU001");
        mockStu.setGender("Male");
        mockStu.setDob(LocalDate.of(2001, 5, 20));

        mockReq = new StudentRequest();
        mockReq.setName("Ravi Kumar");
        mockReq.setStuCode("STU001");
        mockReq.setGender("Male");
        mockReq.setDob(LocalDate.of(2001, 5, 20));
    }

    @Test
    void addStudent_success() {
        when(stuRepo.existsByStuCode("STU001")).thenReturn(false);
        when(stuRepo.save(any(Student.class))).thenReturn(mockStu);

        StudentResponse resp = studentService.addStudent(mockReq);

        assertNotNull(resp);
        assertEquals("Ravi Kumar", resp.getName());
        assertEquals("STU001", resp.getStuCode());
        verify(stuRepo, times(1)).save(any(Student.class));
    }

    @Test
    void addStudent_duplicateCode_throws() {
        when(stuRepo.existsByStuCode("STU001")).thenReturn(true);

        DuplicateResourceException ex = assertThrows(DuplicateResourceException.class,
                () -> studentService.addStudent(mockReq));

        assertTrue(ex.getMessage().contains("already taken"));
        verify(stuRepo, never()).save(any());
    }

    @Test
    void getByStuId_success() {
        when(stuRepo.findById(1L)).thenReturn(Optional.of(mockStu));

        StudentResponse resp = studentService.getByStuId(1L);

        assertEquals(1L, resp.getId());
        assertEquals("Ravi Kumar", resp.getName());
    }

    @Test
    void getByStuId_notFound_throws() {
        when(stuRepo.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> studentService.getByStuId(99L));
    }

    @Test
    void searchByName_returnsResults() {
        when(stuRepo.findByNameContainingIgnoreCase("Ravi")).thenReturn(List.of(mockStu));

        List<StudentResponse> results = studentService.searchByName("Ravi");

        assertEquals(1, results.size());
        assertEquals("Ravi Kumar", results.get(0).getName());
    }
}
