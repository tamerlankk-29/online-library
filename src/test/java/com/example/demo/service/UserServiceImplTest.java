package com.example.demo.service;

import com.example.demo.dto.request.ChangePasswordRequest;
import com.example.demo.dto.request.ProfileUpdateRequest;
import com.example.demo.dto.response.UserResponse;
import com.example.demo.entity.Role;
import com.example.demo.entity.RoleName;
import com.example.demo.entity.User;
import com.example.demo.entity.UserStatus;
import com.example.demo.mapper.UserMapper;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.impl.UserServiceImpl;
import org.junit.jupiter.api.*;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.Set;

class UserServiceImplTest {

    @Mock private UserRepository userRepository;
    @Mock private RoleRepository roleRepository;
    @Mock private PasswordEncoder passwordEncoder;
    @Mock private UserMapper userMapper;

    @InjectMocks private UserServiceImpl userService;

    private AutoCloseable mocks;

    @BeforeEach
    void setup() {
        mocks = MockitoAnnotations.openMocks(this);
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("user@mail", "pass")
        );
    }

    @AfterEach
    void tearDown() throws Exception {
        SecurityContextHolder.clearContext();
        if (mocks != null) mocks.close();
    }

    @Test
    void getCurrent_shouldReturnMappedUser() {
        User user = User.builder()
                .id(1L)
                .email("user@mail")
                .fullName("User One")
                .status(UserStatus.ACTIVE)
                .roles(Set.of(Role.builder().id(1L).name(RoleName.USER).build()))
                .build();
        Mockito.when(userRepository.findByEmail("user@mail")).thenReturn(Optional.of(user));
        UserResponse resp = new UserResponse();
        resp.setId(1L);
        resp.setEmail("user@mail");
        resp.setFullName("User One");
        resp.setStatus("ACTIVE");
        Mockito.when(userMapper.toResponse(user)).thenReturn(resp);

        UserResponse out = userService.getCurrent();
        Assertions.assertEquals("user@mail", out.getEmail());
        Assertions.assertEquals("User One", out.getFullName());
    }

    @Test
    void changePassword_shouldThrow_whenOldNotMatch() {
        User user = new User();
        user.setEmail("user@mail");
        user.setPasswordHash("ENC");
        Mockito.when(userRepository.findByEmail("user@mail")).thenReturn(Optional.of(user));
        Mockito.when(passwordEncoder.matches("old", "ENC")).thenReturn(false);

        ChangePasswordRequest req = new ChangePasswordRequest();
        req.setOldPassword("old");
        req.setNewPassword("newStrong");

        Assertions.assertThrows(IllegalArgumentException.class, () -> userService.changePassword(req));
        Mockito.verify(userRepository, Mockito.never()).save(Mockito.any());
    }

    @Test
    void changePassword_shouldEncodeAndSave() {
        User user = new User();
        user.setEmail("user@mail");
        user.setPasswordHash("ENC");
        Mockito.when(userRepository.findByEmail("user@mail")).thenReturn(Optional.of(user));
        Mockito.when(passwordEncoder.matches("old", "ENC")).thenReturn(true);
        Mockito.when(passwordEncoder.encode("newStrong")).thenReturn("NEW");
        Mockito.when(userRepository.save(Mockito.any(User.class))).thenAnswer(inv -> inv.getArgument(0));

        ChangePasswordRequest req = new ChangePasswordRequest();
        req.setOldPassword("old");
        req.setNewPassword("newStrong");

        userService.changePassword(req);
        Assertions.assertEquals("NEW", user.getPasswordHash());
        Mockito.verify(userRepository).save(Mockito.any(User.class));
    }

    @Test
    void updateProfile_shouldChangeFullName() {
        User user = new User();
        user.setEmail("user@mail");
        user.setFullName("Old");
        Mockito.when(userRepository.findByEmail("user@mail")).thenReturn(Optional.of(user));
        Mockito.when(userMapper.toResponse(Mockito.any(User.class))).thenAnswer(inv -> {
            User u = inv.getArgument(0);
            UserResponse r = new UserResponse();
            r.setEmail(u.getEmail());
            r.setFullName(u.getFullName());
            r.setStatus("ACTIVE");
            return r;
        });

        ProfileUpdateRequest req = new ProfileUpdateRequest();
        req.setFullName("New Name");
        UserResponse out = userService.updateProfile(req);
        Assertions.assertEquals("New Name", out.getFullName());
    }
}
