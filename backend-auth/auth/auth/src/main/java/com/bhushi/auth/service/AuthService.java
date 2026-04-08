package com.bhushi.auth.service;

import com.bhushi.auth.dto.AuthRequestDto;
import com.bhushi.auth.entity.Users;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.RequestBody;

public interface AuthService {

    String generateJwt(AuthRequestDto authRequestDto) throws Exception;

    String checkJwt(String jwt);

    void createUser(Users user);
}
