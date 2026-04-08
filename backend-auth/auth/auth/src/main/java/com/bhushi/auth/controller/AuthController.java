package com.bhushi.auth.controller;

import com.bhushi.auth.dto.AuthRequestDto;
import com.bhushi.auth.entity.Users;
import com.bhushi.auth.security.JWTUtil;
import com.bhushi.auth.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;


    @CrossOrigin(origins = "http://localhost:3000",methods = RequestMethod.POST)
    @PostMapping("/authenticate")
    public ResponseEntity<String> generateToken(@RequestBody AuthRequestDto authRequestDto) throws Exception{
        String jwt = authService.generateJwt(authRequestDto);
        if(jwt.equalsIgnoreCase("No User Found")) {
            return new ResponseEntity<>(jwt,HttpStatus.UNAUTHORIZED);
        }
        return new ResponseEntity<>(jwt,HttpStatus.OK);
    }

    @PostMapping("/checkJwtWithParam")
    public String checkJwtIsValid(@RequestBody String jwt) {
        System.out.println("Coming in checkJwtWith Param: "+jwt);
        String result = authService.checkJwt(jwt);
        System.out.println("going out checkJwtWith result: "+result);
        return result;
    }

    @PostMapping("/createUser")
    public Users addUser(@RequestBody Users user) {
        authService.createUser(user);
        return user;
    }
}
