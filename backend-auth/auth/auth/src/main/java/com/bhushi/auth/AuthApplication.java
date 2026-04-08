package com.bhushi.auth;

import com.bhushi.auth.entity.Users;
import com.bhushi.auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.annotation.PostConstruct;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@SpringBootApplication
public class AuthApplication {

	@Autowired
	UserRepository userRepository;


//	@PostConstruct							//As we want this to be done immediately after app start up
//	public void initUsers() {
//		List<Users> users = Stream.of(
//				new Users(1001,"bhushi_admin","admin","bhushi_admin@gmail.com","ADMIN"),
//				new Users(1002,"bhushi_app_admin","app_bhushi@08","bhushi_user_1@gmail.com","ADMIN"),
//				new Users(1003,"bhushi_user_2","user_2","bhushi_user_2@gmail.com","ADMIN"),
//				new Users(1004,"bhushi_user_3","user_3","bhushi_user_3@gmail.com","ADMIN")
//		).collect(Collectors.toList());
//		userRepository.saveAll(users);
//	}

	public static void main(String[] args) {
		SpringApplication.run(AuthApplication.class, args);
	}

}
