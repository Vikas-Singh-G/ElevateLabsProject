package com.jv.jobportal.controller;

import com.jv.jobportal.model.Job;
import com.jv.jobportal.model.User;
import com.jv.jobportal.service.ApplicationService;
import com.jv.jobportal.service.JobService;
import com.jv.jobportal.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ApplicantController {
    private final JobService jobService;
    private final UserService userService;
    private final ApplicationService applicationService;
    public ApplicantController(JobService js, UserService us, ApplicationService aps){
        this.jobService = js; this.userService = us; this.applicationService = aps;
    }

    @PostMapping("/jobs/{id}/apply")
    public String applyToJob(@PathVariable Long id, Authentication auth, @RequestParam String coverLetter){
        Job job = jobService.findById(id).orElseThrow();
        User applicant = userService.findByEmail(auth.getName()).orElseThrow();
        applicationService.apply(job, applicant, coverLetter);
        return "redirect:/applicant/applications";
    }

    @GetMapping("/applicant/applications")
    public String myApplications(Authentication auth, Model model){
        User applicant = userService.findByEmail(auth.getName()).orElseThrow();
        model.addAttribute("applications", applicationService.findByApplicant(applicant));
        return "applicant_applications";
    }
}
