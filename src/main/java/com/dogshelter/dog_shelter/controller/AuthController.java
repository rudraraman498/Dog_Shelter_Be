package com.dogshelter.dog_shelter.controller;



import com.dogshelter.dog_shelter.dto.LoginRequest;
import com.dogshelter.dog_shelter.dto.LoginResponse;
import com.dogshelter.dog_shelter.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class AuthController {
    private final UserService userService;
    public AuthController(UserService userService) {
        this.userService = userService;
    }

    /**
     * POST /api/login
     * Request JSON: { "username": "foo", "password": "bar" }
     * Response JSON: { "token": "…", "username": "foo" }
     */
    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest req) {
        String token = userService.login(req.getUsername(), req.getPassword());
        return new LoginResponse(token, req.getUsername());
    }
}
