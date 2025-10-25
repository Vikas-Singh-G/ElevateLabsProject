package com.jv.jobportal;

import com.jv.jobportal.service.JobService;
import com.jv.jobportal.repository.JobRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class JobControllerTest {
    @Test
    void createJob_basic() {
        JobRepository repo = Mockito.mock(JobRepository.class);
        Mockito.when(repo.save(Mockito.any())).thenAnswer(i -> i.getArgument(0));
        JobService svc = new JobService(repo);
        var j = svc.create(new com.jv.jobportal.model.Job("T","D","Loc", null));
        assertEquals("T", j.getTitle());
    }
}
