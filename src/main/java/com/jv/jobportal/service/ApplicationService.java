package com.jv.jobportal.service;

import com.jv.jobportal.model.Application;
import com.jv.jobportal.model.Job;
import com.jv.jobportal.model.User;
import com.jv.jobportal.repository.ApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationService {
    private final ApplicationRepository repo;
    public ApplicationService(ApplicationRepository repo){this.repo=repo;}
    public Application apply(Job job, User applicant, String coverLetter){
        Application a = new Application(job, applicant, coverLetter);
        return repo.save(a);
    }
    public List<Application> findByApplicant(User user){ return repo.findByApplicant(user); }
    public List<Application> findByJob(Job job){ return repo.findByJob(job); }
}
