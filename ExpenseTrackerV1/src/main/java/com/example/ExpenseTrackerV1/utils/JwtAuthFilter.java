package com.example.ExpenseTrackerV1.utils;

import com.example.ExpenseTrackerV1.entity.User;
import com.example.ExpenseTrackerV1.repositiory.IUserRepository;
import com.example.ExpenseTrackerV1.service.UserService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Optional;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    //    @Autowired
//    private JwtUtil jwtUtil;
//    @Autowired private UserService userService;
    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private IUserRepository userRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {


        String path = request.getRequestURI();
        if (path.startsWith("/api/auth/")) {
            filterChain.doFilter(request, response);
            return;
        }
        String authHeader = request.getHeader("Authorization");
        String email = null;
        String token = null;

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
            email = jwtUtil.extractEmail(token);
        }
        System.out.println("JWT: " + token);
        System.out.println("Authenticated user: " + SecurityContextHolder.getContext().getAuthentication());
        if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            Optional<User> optionalUser = userRepository.findByEmail(email);
            if (optionalUser.isPresent() && jwtUtil.validateToken(token, optionalUser.get())) {
                User user = optionalUser.get();

                // Wrap in UsernamePasswordAuthenticationToken with empty authorities
                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(
                                user, null, new ArrayList<>()); // empty list for authorities
                SecurityContextHolder.getContext().setAuthentication(authToken);
                System.out.println("Authenticated user set: " +
                        SecurityContextHolder.getContext().getAuthentication().getPrincipal());
            }
        }
        filterChain.doFilter(request, response);
    }
}
