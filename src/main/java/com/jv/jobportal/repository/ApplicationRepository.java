package com.jv.jobportal.repository;

import com.jv.jobportal.model.Application;
import com.jv.jobportal.model.Job;
import com.jv.jobportal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByApplicant(User user);
    List<Application> findByJob(Job job);
}
