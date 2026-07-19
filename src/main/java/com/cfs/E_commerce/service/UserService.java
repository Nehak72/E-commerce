package com.cfs.E_commerce.service;

import com.cfs.E_commerce.model.User;
import com.cfs.E_commerce.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    // SIGNUP
    public User registerUser(User user) {

        // 🔍 DEBUG LINE (ONLY FOR TESTING)
        System.out.println("RAW PASSWORD = " + user.getPassword());

        if (userRepo.findByEmail(user.getEmail()) != null) {
            throw new RuntimeException("Email already exists");
        }

        user.setPassword(encoder.encode(user.getPassword()));

        return userRepo.save(user);
    }


    // LOGIN
    public User loginUser(String email, String password) {

        System.out.println("EMAIL = " + email);
        System.out.println("RAW PASSWORD = " + password);

        User user = userRepo.findByEmail(email);


        if (user == null) {
            throw new RuntimeException("User not found");
        }

        if (!encoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return user;
    }

    // GET ALL USERS
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }
}