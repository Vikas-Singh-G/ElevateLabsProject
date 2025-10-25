package com.jv.jobportal.repository;

import com.jv.jobportal.model.Job;
import com.jv.jobportal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByEmployer(User employer);
    List<Job> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String t, String d);
    List<Job> findByLocationContainingIgnoreCase(String location);
}
