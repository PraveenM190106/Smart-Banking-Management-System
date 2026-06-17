package com.bankingsystem.controller;

import com.bankingsystem.model.LoginRequest;
import com.bankingsystem.model.User;
import com.bankingsystem.repository.UserRepository;
import com.bankingsystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    @GetMapping("/test")
    public String test() {
        return "Controller Working";
    }

    @GetMapping("/register-test")
    public String registerTest() {

        User user = new User();

        user.setName("Praveen");
        user.setEmail("praveen@gmail.com");
        user.setPassword("1234");
        user.setMobile("9677463432");

        userRepository.save(user);

        return "User Registered Successfully";
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        return userService.loginUser(
                request.getEmail(),
                request.getPassword()
        );
    }
}