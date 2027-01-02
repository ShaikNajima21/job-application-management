package com.example.jobportal.controller;

import com.example.jobportal.entity.Application;
import com.example.jobportal.repository.ApplicationRepository;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class RecruiterController {

    private final ApplicationRepository applications;

    public RecruiterController(ApplicationRepository applications) {
        this.applications = applications;
    }

    @GetMapping("/api/recruiter/applications")
    public List<Application> applicants(Authentication auth) {
        return applications.findByJobRecruiterEmail(auth.getName());
    }
}