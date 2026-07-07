package com.example.project;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import static org.junit.jupiter.api.Assertions.*;

import com.example.project.controller.AttendanceController;

@SpringBootTest
class ProjectApplicationTests {

    @Autowired
    private ApplicationContext context;

    @Test
    void contextLoads() {
        // verifies that the Spring application context loads without errors
        assertNotNull(context);
    }

    @Test
    void attendanceControllerBeanExists() {
        AttendanceController controller = context.getBean(AttendanceController.class);
        assertNotNull(controller, "AttendanceController should be present in the application context");
    }
}
