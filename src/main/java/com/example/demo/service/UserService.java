package com.example.demo.service;

import com.example.demo.dto.request.AdminCreateUserRequest;
import com.example.demo.dto.request.AdminUpdateRolesRequest;
import com.example.demo.dto.request.ChangePasswordRequest;
import com.example.demo.dto.request.ProfileUpdateRequest;
import com.example.demo.dto.response.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse getCurrent();
    UserResponse updateProfile(ProfileUpdateRequest request);
    void changePassword(ChangePasswordRequest request);

    // Admin
    UserResponse createUser(AdminCreateUserRequest request);
    UserResponse updateRoles(Long userId, AdminUpdateRolesRequest request);
    void blockUser(Long userId);
    void unblockUser(Long userId);
    void deleteUser(Long userId);
    List<UserResponse> getAll();
}
