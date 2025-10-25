package com.jv.jobportal.service;

import com.jv.jobportal.model.Role;
import com.jv.jobportal.model.User;
import com.jv.jobportal.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public UserService(UserRepository ur, PasswordEncoder pe){this.userRepository=ur; this.passwordEncoder=pe;}
    public User registerApplicant(String name, String email, String rawPassword){
        if(userRepository.findByEmail(email).isPresent()) throw new RuntimeException("Email already used");
        User u = new User(name, email, passwordEncoder.encode(rawPassword), Role.ROLE_APPLICANT);
        return userRepository.save(u);
    }
    public User registerEmployer(String name, String email, String rawPassword){
        if(userRepository.findByEmail(email).isPresent()) throw new RuntimeException("Email already used");
        User u = new User(name, email, passwordEncoder.encode(rawPassword), Role.ROLE_EMPLOYER);
        return userRepository.save(u);
    }
    public Optional<User> findByEmail(String email){ return userRepository.findByEmail(email); }
}
