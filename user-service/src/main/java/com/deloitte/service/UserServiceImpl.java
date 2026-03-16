package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.deloitte.exception.AppException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.deloitte.dto.Issue;
import com.deloitte.entity.User;
import com.deloitte.feigns.IssueFeign;
import com.deloitte.repository.UserRepository;


@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private IssueFeign issuefeign;
	
    // Create logger - ONE per class
	private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);
	

	@Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }


    @Override
    public User createUser(User user) {
    	logger.info("Attempting to register new user with: email {}",user.getEmail());
        // Check if email already exists
        if (userRepository.existsByEmail(user.getEmail())) {
        logger.warn("Registration Failed- Email already exists {}",user.getEmail());
        	throw new AppException("User with email " + user.getEmail() + " already exists", 409);
        }
        logger.info("User registered successfully");
         return userRepository.save(user);
    }


	@Override
	public User Login(String email, String password) {
	    logger.info("Login attempt for email: {}", email);
        User user = userRepository.findByEmailAndPassword(email, password);
        if(user == null) {
            logger.warn("Login failed - Invalid credentials for email: {}", email);
        	throw new RuntimeException();
        }
        logger.info("User logged in successfully: {}", email);
		return user;
	}


	@Override
	public User getUserById(Integer userId) {
	    logger.info("Fetching user by ID: {}", userId);
		return userRepository.findById(userId)
	     .orElseThrow(() -> new AppException("User not found with id: " + userId, 404));
	}
	
	@Override
	public List<Issue> getIssuesByAssigneeId(Integer userId) {
        logger.info("Fetching issues for assignee ID: {}", userId);
	       userRepository.findById(userId)
	            .orElseThrow(() -> new AppException("User not found with id: " + userId, 404));

	    return issuefeign.getIssuesByAssigneeId(userId);
	}





}
