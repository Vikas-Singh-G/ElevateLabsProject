package com.jv.jobportal.config;

import com.jv.jobportal.model.Job;
import com.jv.jobportal.model.Role;
import com.jv.jobportal.model.User;
import com.jv.jobportal.repository.JobRepository;
import com.jv.jobportal.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner init(UserRepository userRepo, JobRepository jobRepo, PasswordEncoder encoder) {
        return args -> {
            if (userRepo.findByEmail("employer@example.com").isEmpty()) {
                User emp = new User("Acme Ltd.", "employer@example.com", encoder.encode("password"), Role.ROLE_EMPLOYER);
                userRepo.save(emp);
                Job j = new Job("Java Backend Developer", "We need a Spring Boot developer", "Remote", emp);
                jobRepo.save(j);
            }
            if (userRepo.findByEmail("applicant@example.com").isEmpty()) {
                User app = new User("Vikas Singh", "applicant@example.com", encoder.encode("password"), Role.ROLE_APPLICANT);
                userRepo.save(app);
            }
        };
    }
}
