package com.example.springbootmvc.service;

import com.example.springbootmvc.dto.LoginRequest;
import com.example.springbootmvc.dto.LoginResponse;
import com.example.springbootmvc.dto.UserCreateRequest;
import com.example.springbootmvc.dto.UserResponse;
import com.example.springbootmvc.dto.UserUpdateRequest;

public interface UserService {
    UserResponse create(UserCreateRequest request);

    UserResponse update(Long id, UserUpdateRequest request);

    void delete(Long id);

    UserResponse getById(Long id);

    LoginResponse login(LoginRequest request);
}
