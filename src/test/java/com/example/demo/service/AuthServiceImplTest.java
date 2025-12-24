package com.example.demo.service;

import com.example.demo.dto.request.RegisterRequest;
import com.example.demo.dto.response.UserResponse;
import com.example.demo.entity.Role;
import com.example.demo.entity.RoleName;
import com.example.demo.entity.User;
import com.example.demo.entity.UserStatus;
import com.example.demo.mapper.UserMapper;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtTokenService;
import com.example.demo.service.impl.AuthServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.Set;

class AuthServiceImplTest {

    @Mock private UserRepository userRepository;
    @Mock private RoleRepository roleRepository;
    @Mock private PasswordEncoder passwordEncoder;
    @Mock private AuthenticationManager authenticationManager;
    @Mock private JwtTokenService jwtTokenService;
    @Mock private UserMapper userMapper;

    @InjectMocks private AuthServiceImpl authService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void register_shouldThrow_whenEmailExists() {
        RegisterRequest req = new RegisterRequest();
        req.setEmail("test@mail");
        req.setPassword("secret123");
        req.setFullName("Test User");
        Mockito.when(userRepository.existsByEmail("test@mail")).thenReturn(true);

        Assertions.assertThrows(IllegalArgumentException.class, () -> authService.register(req));
    }

    @Test
    void register_shouldCreateActiveUserWithUserRole() {
        RegisterRequest req = new RegisterRequest();
        req.setEmail("test@mail");
        req.setPassword("secret123");
        req.setFullName("Test User");

        Mockito.when(userRepository.existsByEmail("test@mail")).thenReturn(false);
        Mockito.when(roleRepository.findByName(RoleName.USER)).thenReturn(Optional.of(Role.builder().id(1L).name(RoleName.USER).build()));
        Mockito.when(passwordEncoder.encode("secret123")).thenReturn("ENC");
        Mockito.when(userRepository.save(Mockito.any(User.class))).thenAnswer(inv -> inv.getArgument(0));
        Mockito.when(userMapper.toResponse(Mockito.any(User.class))).thenAnswer(inv -> {
            User u = inv.getArgument(0);
            UserResponse r = new UserResponse();
            r.setId(1L);
            r.setEmail(u.getEmail());
            r.setFullName(u.getFullName());
            r.setStatus(u.getStatus().name());
            return r;
        });

        UserResponse resp = authService.register(req);
        Assertions.assertEquals("test@mail", resp.getEmail());
        Mockito.verify(userRepository).save(Mockito.argThat(u ->
                u.getStatus() == UserStatus.ACTIVE &&
                        u.getPasswordHash().equals("ENC") &&
                        u.getRoles().stream().map(Role::getName).anyMatch(RoleName.USER::equals)
        ));
    }
}
