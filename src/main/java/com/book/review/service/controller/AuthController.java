package com.book.review.service.controller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.book.review.service.model.UserLoginRequest;
import com.book.review.service.model.UserLoginResponse;
import com.book.review.service.service.UserService;

@RestController
@RequestMapping("/api")
public class AuthController {
	
	private static final Logger logger = LogManager.getLogger(AuthController.class);
	private UserService userService;
	
	
	
	public AuthController(UserService userService) {
		this.userService = userService;
	}

	@PostMapping("/login")
    public ResponseEntity<UserLoginResponse> login(@RequestBody UserLoginRequest request) {
        logger.info("POST /api/login - Login attempt for user: {}", request.getUserName());
        UserLoginResponse response = userService.authenticateUser(request.getUserName(), request.getPassword());
        logger.info("POST /api/login - User {} authenticated successfully", request.getUserName());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
