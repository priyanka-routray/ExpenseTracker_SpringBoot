package com.example.ExpenseTrackerV1.service;



import com.example.ExpenseTrackerV1.dto.UserLoginDto;
import com.example.ExpenseTrackerV1.dto.UserRegistrationDto;
import com.example.ExpenseTrackerV1.dto.UserResponseDto;
import com.example.ExpenseTrackerV1.entity.User;

import java.util.Optional;

public interface IUserService {
    UserResponseDto register(UserRegistrationDto dto);
    String login(UserLoginDto dto);
    Optional<User> getUserByEmail(String email);
    Optional<User> getCurrentUser();
}
