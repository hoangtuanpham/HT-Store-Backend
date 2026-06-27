package com.example.HTStore.service;

import com.example.HTStore.dto.UserRequest;
import com.example.HTStore.entity.User;
import com.example.HTStore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User createUser(UserRequest request) {
        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(request.getPassword())
                .phone(request.getPhone())
                .address(request.getAddress())
                .avatar(request.getAvatar())
                .enabled(true)
                .role_id(request.getRole_id())
                .build();

        return userRepository.save(user);
    }
}
