package com.book.review.service.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.book.review.service.entity.User;
import com.book.review.service.exception.ResourceNotFoundException;
import com.book.review.service.exception.ServiceException;
import com.book.review.service.model.CreateBookResponse;
import com.book.review.service.model.UserLoginResponse;
import com.book.review.service.repository.UserRepository;
import com.book.review.service.util.JwtUtil;

@Service
public class UserService {

	private static final Logger logger = LogManager.getLogger(UserService.class);
	private final UserRepository userRepository;

	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	public User getUserById(int userId) {
		logger.info("Fetching user with ID: {}", userId);
		User user = userRepository.findById(userId)
			.orElseThrow(() -> {
				logger.error("User not found with ID: {}", userId);
				return new ResourceNotFoundException("User not found with id: " + userId);
			});
		logger.info("User retrieved successfully: {}", user.getUserName());
		return user;
	}
	
	public UserLoginResponse authenticateUser(String userName, String password) {
		logger.info("Authenticating user: {}", userName);
		User user = userRepository.findByUserName(userName)
	            .orElseThrow(() -> {
	            	logger.error("Authentication failed - User not found: {}", userName);
	            	return new ResourceNotFoundException("User not found");
	            });

	        if (!user.getPassword().equals(password)) {
	        	logger.error("Authentication failed - Invalid credentials for user: {}", userName);
	            throw new ServiceException("Invalid credentials");
	        }
	        
	        logger.info("User authenticated successfully: {}, role: {}", userName, user.getRole());
	        String token = JwtUtil.generateToken(userName, user.getRole());
	        return new UserLoginResponse(token, user.getRole());
	}
	
	
}
