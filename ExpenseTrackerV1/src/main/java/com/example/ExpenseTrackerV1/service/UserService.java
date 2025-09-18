package com.example.ExpenseTrackerV1.service;


import com.example.ExpenseTrackerV1.dto.UserLoginDto;
import com.example.ExpenseTrackerV1.dto.UserRegistrationDto;
import com.example.ExpenseTrackerV1.dto.UserResponseDto;
import com.example.ExpenseTrackerV1.entity.User;
import com.example.ExpenseTrackerV1.repositiory.IUserRepository;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class UserService implements IUserService{
    @Autowired
    private IUserRepository userRepository;

    @Override
    public UserResponseDto register(UserRegistrationDto dto) {
        if(userRepository.existsByEmail(dto.getEmail())){
            throw new RuntimeException("Email already in use");
        }
        User user = new User();
        user.setName(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        User saved = userRepository.save(user);
        return new UserResponseDto(saved.getId(), saved.getName(), saved.getEmail());

    }

    @Override
    public String login(UserLoginDto dto) {
        //check if user exist or not
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));
        if(user.getPassword().matches(dto.getPassword())){
            throw new RuntimeException("Invalid email or password");
        }
        return user.getEmail();
    }

    @Override
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public Optional<User> getCurrentUser(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if(auth==null || !auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken){
            return Optional.empty();
        }
        User user = (User) auth.getPrincipal();
        return Optional.of(user);
    }
}
