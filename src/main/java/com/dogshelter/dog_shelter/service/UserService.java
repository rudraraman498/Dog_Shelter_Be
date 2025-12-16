package com.dogshelter.dog_shelter.service;



import com.dogshelter.dog_shelter.model.User;
import com.dogshelter.dog_shelter.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {
    private final UserRepository repo;
    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    /**
     * Attempt login. If username/password match, return a random token;
     * otherwise throw RuntimeException.
     */
    public String login(String username, String password) {
        User user = repo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid credentials");
        }
        return UUID.randomUUID().toString();
    }
}

