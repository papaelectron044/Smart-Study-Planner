
package com.vinit.smart_study_planner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SmartStudyPlannerApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmartStudyPlannerApplication.class, args);
    }

    @GetMapping("/api/hello")
    public String hello() {
        return "Smart Study Planner Backend is running!";
    }
}
