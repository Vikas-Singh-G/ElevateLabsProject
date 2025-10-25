package com.jv.jobportal;

import com.jv.jobportal.service.UserService;
import com.jv.jobportal.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class AuthControllerTest {
    @Test
    void registerApplicant_success() {
        UserRepository repo = Mockito.mock(UserRepository.class);
        Mockito.when(repo.findByEmail("x@x.com")).thenReturn(Optional.empty());
        Mockito.when(repo.save(Mockito.any())).thenAnswer(i -> i.getArgument(0));
        UserService svc = new UserService(repo, new BCryptPasswordEncoder());
        var u = svc.registerApplicant("name", "x@x.com", "pass");
        assertEquals("x@x.com", u.getEmail());
        assertNotEquals("pass", u.getPassword());
    }
}
