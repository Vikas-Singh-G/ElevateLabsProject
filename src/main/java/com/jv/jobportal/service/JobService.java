package com.jv.jobportal.service;

import com.jv.jobportal.model.Job;
import com.jv.jobportal.model.User;
import com.jv.jobportal.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobService {
    private final JobRepository jobRepository;
    public JobService(JobRepository repo){this.jobRepository=repo;}
    public Job create(Job job){return jobRepository.save(job);}
    public List<Job> findAll(){return jobRepository.findAll();}
    public Optional<Job> findById(Long id){return jobRepository.findById(id);}
    public List<Job> search(String q){ return jobRepository.findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(q,q); }
    public List<Job> findByEmployer(User employer){ return jobRepository.findByEmployer(employer); }
}
