package com.example.taskcreate.service;

import com.example.taskcreate.model.User;
import com.example.taskcreate.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) { this.userRepository = userRepository; }
    public User findUserById(Long id) { return userRepository.findById(id); }
}
