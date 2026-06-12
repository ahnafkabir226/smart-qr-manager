package com.ahnaf.smartqrmanager.service;

import com.ahnaf.smartqrmanager.entity.User;
import com.ahnaf.smartqrmanager.repository.UserRepository;
import com.ahnaf.smartqrmanager.security.JwtService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    public User registerUser(User user) {
    user.setPassword(passwordEncoder.encode(user.getPassword()));
    user.setCreatedAt(LocalDateTime.now());
    return userRepository.save(user);
}

public String loginUser(String username, String password) {

    

    Optional<User> optionalUser = userRepository.findByUsername(username);

    if (optionalUser.isEmpty()) {
        return null;
    }

    User user = optionalUser.get();

    if (!passwordEncoder.matches(password, user.getPassword())) {
        return null;
    }

    return jwtService.generateToken(username);
}
}