package com.example.jobportal.controller;

import com.example.jobportal.entity.*;
import com.example.jobportal.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
public class ApplicationController {

    private final ApplicationRepository applications;
    private final JobRepository jobs;
    private final UserRepository users;

    public ApplicationController(ApplicationRepository applications,
                                 JobRepository jobs, UserRepository users) {
        this.applications = applications;
        this.jobs = jobs;
        this.users = users;
    }

    private User currentUser(Authentication auth) {
        return users.findByEmail(auth.getName()).orElseThrow();
    }

    @PostMapping("/api/jobs/{jobId}/apply")
    public Application apply(@PathVariable Long jobId, Authentication auth) {
        User candidate = currentUser(auth);
        Job job = jobs.findById(jobId).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Job not found"));
        if (applications.existsByJobIdAndCandidateId(jobId, candidate.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Already applied");
        }
        Application application = new Application();
        application.setJob(job);
        application.setCandidate(candidate);
        return applications.save(application);
    }

    @GetMapping("/api/applications")
    public List<Application> mine(Authentication auth) {
        return applications.findByCandidateId(currentUser(auth).getId());
    }

    @PatchMapping("/api/applications/{id}/status")
    public Application updateStatus(@PathVariable Long id,
                                    @RequestParam Status status,
                                    Authentication auth) {
        Application application = applications.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Application not found"));
        User owner = application.getJob().getRecruiter();
        if (owner == null || !owner.getEmail().equals(auth.getName())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not your job");
        }
        application.setStatus(status);
        return applications.save(application);
    }
}