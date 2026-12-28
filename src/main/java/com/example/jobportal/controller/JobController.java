package com.example.jobportal.controller;

import com.example.jobportal.entity.Job;
import com.example.jobportal.repository.*;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobRepository jobs;
    private final UserRepository users;

    public JobController(JobRepository jobs, UserRepository users) {
        this.jobs = jobs;
        this.users = users;
    }

    @PostMapping
    public Job create(@Valid @RequestBody Job job, Authentication auth) {
        job.setId(null);
        job.setRecruiter(users.findByEmail(auth.getName()).orElseThrow());
        return jobs.save(job);
    }

    @GetMapping
    public List<Job> search(@RequestParam(defaultValue = "") String keyword) {
        return jobs.findByTitleContainingIgnoreCase(keyword);
    }
}