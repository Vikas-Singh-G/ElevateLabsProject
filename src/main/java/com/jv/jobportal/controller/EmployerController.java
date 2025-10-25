package com.jv.jobportal.controller;

import com.jv.jobportal.model.Job;
import com.jv.jobportal.model.User;
import com.jv.jobportal.service.JobService;
import com.jv.jobportal.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EmployerController {
    private final JobService jobService;
    private final UserService userService;
    public EmployerController(JobService js, UserService us){ this.jobService=js; this.userService=us; }

    @GetMapping("/employer/jobs")
    public String myJobs(Authentication auth, Model model){
        User employer = userService.findByEmail(auth.getName()).orElseThrow();
        model.addAttribute("jobs", jobService.findByEmployer(employer));
        return "employer_jobs";
    }

    @GetMapping("/employer/jobs/new")
    public String newJobForm(){ return "create_job"; }

    @PostMapping("/employer/jobs")
    public String createJob(Authentication auth, @RequestParam String title, @RequestParam String description, @RequestParam String location){
        User employer = userService.findByEmail(auth.getName()).orElseThrow();
        Job j = new Job(title, description, location, employer);
        jobService.create(j);
        return "redirect:/employer/jobs";
    }
}
