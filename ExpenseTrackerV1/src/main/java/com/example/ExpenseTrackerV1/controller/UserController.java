package com.example.ExpenseTrackerV1.controller;


import com.example.ExpenseTrackerV1.dto.UserLoginDto;
import com.example.ExpenseTrackerV1.dto.UserRegistrationDto;
import com.example.ExpenseTrackerV1.dto.UserResponseDto;
import com.example.ExpenseTrackerV1.entity.User;
import com.example.ExpenseTrackerV1.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class UserController {

    @Autowired
    private IUserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> register(@RequestBody UserRegistrationDto dto){
        return ResponseEntity.ok(userService.register(dto));
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserLoginDto dto){
        return ResponseEntity.ok(userService.login(dto));
    }

    @PostMapping
    public ResponseEntity<User> getUserByEmail(@RequestBody String email){
        User user = userService.getUserByEmail(email)
                .orElseThrow(()-> new RuntimeException("User not found"));
        return ResponseEntity.ok(user);
    }


}
