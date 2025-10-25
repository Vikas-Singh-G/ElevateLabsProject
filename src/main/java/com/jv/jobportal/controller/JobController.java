package com.jv.jobportal.controller;

import com.jv.jobportal.model.Job;
import com.jv.jobportal.service.JobService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class JobController {
    private final JobService jobService;
    public JobController(JobService js){this.jobService=js;}
    @GetMapping({"/", "/jobs"})
    public String listJobs(@RequestParam(required=false) String q, Model model){
        List<Job> jobs = (q==null || q.isBlank()) ? jobService.findAll() : jobService.search(q);
        model.addAttribute("jobs", jobs);
        model.addAttribute("q", q);
        return "jobs";
    }
    @GetMapping("/jobs/{id}")
    public String jobDetails(@PathVariable Long id, Model model){
        Job job = jobService.findById(id).orElseThrow();
        model.addAttribute("job", job);
        return "job_details";
    }
}
