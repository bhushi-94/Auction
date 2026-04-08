package com.bhushi.auth.service;

import com.bhushi.auth.dto.AuthRequestDto;
import com.bhushi.auth.entity.Users;
import com.bhushi.auth.repository.UserRepository;
import com.bhushi.auth.security.JWTUtil;
import io.jsonwebtoken.ExpiredJwtException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class AuthServiceImpl implements AuthService{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JWTUtil jwtUtil;

    @Autowired
    private CustomUserDetailService customUserDetailService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Override
    public String generateJwt(AuthRequestDto authRequestDto) throws Exception {
        Users users;
        System.out.println("Inside AuthController -> authenticate");
        try{
            UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(
                    authRequestDto.getUsername(),authRequestDto.getPassword());
            users = userRepository.findByUserName(authRequestDto.getUsername());
        } catch(Exception e) {
            System.out.println(e);
            return "No User Found";
        }
        if(users == null) {
            return "No User Found";
        }
        String jwt = jwtUtil.generateToken(new User(authRequestDto.getUsername(),authRequestDto.getPassword(), new ArrayList<>()));
        System.out.println("jwt: "+jwt);
        return jwt;
    }

    @Override
    public String checkJwt(String jwt) {
        String isJwtValid="true";
        String userName = null;
        try{
            if(jwt != null && jwt.startsWith("Bearer ")) {
                jwt = jwt.substring(7);
                userName = jwtUtil.extractUsername(jwt);
            }
            if(userName != null) {
                UserDetails userDetails = customUserDetailService.loadUserByUsername(userName);
                if(!jwtUtil.validateToken(jwt, userDetails)) {
                    isJwtValid="false";
                }
            }
        } catch(ExpiredJwtException e) {
            System.out.println("ExpiredJwtException: "+e);
            isJwtValid="false";
        }
        return isJwtValid;
    }

    @Override
    public void createUser(Users user) {
//        user.setRole("VIEWER");
        Users createdUser = userRepository.save(user);
    }
}
