package com.management.sms.controller;
import com.management.sms.service.StudentService;
import com.management.sms.service.CourseService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
@WebMvcTest(StudentController.class)
class StudentControllerTest {
@Autowired MockMvc mockMvc;
@MockBean StudentService studentService;
@MockBean CourseService courseService;
@Test void endpointExists() throws Exception { mockMvc.perform(get("/api/student/courses/search").param("name","java")).andExpect(status().is4xxClientError()); }
}