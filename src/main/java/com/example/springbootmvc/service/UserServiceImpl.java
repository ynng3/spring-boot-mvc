package com.example.springbootmvc.service;

import com.example.springbootmvc.domain.user.User;
import com.example.springbootmvc.domain.user.UserRepository;
import com.example.springbootmvc.dto.LoginRequest;
import com.example.springbootmvc.dto.LoginResponse;
import com.example.springbootmvc.dto.UserCreateRequest;
import com.example.springbootmvc.dto.UserResponse;
import com.example.springbootmvc.dto.UserUpdateRequest;
import com.example.springbootmvc.exception.ResourceNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserResponse create(UserCreateRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new IllegalArgumentException("Username is already in use.");
        }
        if (userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email is already in use.");
        }

        String encodedPassword = passwordEncoder.encode(request.password());
        User savedUser = userRepository.save(new User(request.username(), encodedPassword, request.email()));
        return UserResponse.from(savedUser);
    }

    @Override
    public UserResponse update(Long id, UserUpdateRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found. id=" + id));

        if (userRepository.existsByUsernameAndIdNot(request.username(), id)) {
            throw new IllegalArgumentException("Username is already in use.");
        }
        if (userRepository.existsByEmailAndIdNot(request.email(), id)) {
            throw new IllegalArgumentException("Email is already in use.");
        }

        user.setUsername(request.username());
        user.setEmail(request.email());

        return UserResponse.from(user);
    }

    @Override
    public void delete(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found. id=" + id));
        userRepository.delete(user);
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found. id=" + id));
        return UserResponse.from(user);
    }

    @Override
    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request) {
        return userRepository.findByUsername(request.username())
                .map(user -> {
                    if (passwordEncoder.matches(request.password(), user.getPassword())) {
                        return LoginResponse.success(user.getId(), user.getUsername());
                    }
                    return LoginResponse.fail("Invalid password.");
                })
                .orElseGet(() -> LoginResponse.fail("User does not exist."));
    }
}
