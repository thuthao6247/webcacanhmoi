package com.webcacanh.service;

import com.webcacanh.entity.User;
import com.webcacanh.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Sửa để nhận 3 String từ Controller
    public User register(String name, String email, String password) {
        if (userRepository.findByEmail(email) != null) {
            return null;
        }
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setRole("USER");
        return userRepository.save(user);
    }

    public User login(String email, String password) {
        User user = userRepository.findByEmail(email);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public User updateProfile(User currentUser, String name, String phone) {
        currentUser.setName(name);
        currentUser.setPhone(phone);
        return userRepository.save(currentUser);
    }
}