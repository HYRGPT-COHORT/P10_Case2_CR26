package com.deloitte.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;

import com.deloitte.dto.Issue;
import com.deloitte.dto.LoginDto;
import com.deloitte.entity.User;
import com.deloitte.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	
	
	/**
	 * 	Retrieve all users in the system
	 * @return ResponseEntity containing a list of all users with HTTP 200 OK status
	 */
	@GetMapping("")
	public ResponseEntity<List<User>>  getAllUsers(){
		List<User> users = userService.getAllUsers();
		return ResponseEntity.ok(users);
	}
	
	
	
	/**
	 * Create new user (Sign Up), considering 0 for Project Owner and 1 for Assignee in Role
	 * @param user, the user object containing name, email, password, and role
	 * @return ResponseEntity with success message and generated userId (201 Created) 
     *         or error message (400 Bad Request) if email already exists

	 */
    @PostMapping("")
    public ResponseEntity<String> createUser(@RequestBody User user) {
        try {
            User createdUser = userService.createUser(user);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Your account is created successfully. User ID: " + createdUser.getUserId());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }
    
    


    /**
     *   Login the user (sign in)
     * @param loginDto the login credentials containing email and password
     * @return ResponseEntity with authenticated user object (200 OK) if successful,
     *         or error message (401 Unauthorized) if credentials are invalid

     */
    @PostMapping("/login")
    public ResponseEntity<Object> loginUser(@RequestBody LoginDto loginDto) {
        try {
            User user = userService.Login(loginDto.getEmail(), loginDto.getPassword());
            return ResponseEntity.ok(user);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(e.getMessage());
        }
    }
    
    /**
     * Find the user by id
     * @param userId  the unique identifier of the user to retrieve
     * @return ResponseEntity with the user object (200 OK) if found,
     *         or 404 Not Found if user doesn't exist
     */
    @GetMapping("/{userId}")
    public 	ResponseEntity<User> getUserById(@PathVariable Integer userId){
    	User user = userService.getUserById(userId);
    	if(user!=null) {
    		return ResponseEntity.ok(user);
    	}else {
    		return ResponseEntity.notFound().build();
    	}
    }
    
    
    //Inter-service communication
    //Fetch issues based on assignee id
    /**
     * 
     * @param userId  the unique identifier of the user (assignee)
     * @return ResponseEntity containing a list of issues assigned to the user in issue with HTTP 200 OK status.
     */
    @GetMapping("/{userId}/issues")
    public ResponseEntity<List<Issue>> getIssuesByUserId(@PathVariable Integer userId) {
    	List<Issue> issues = userService.getIssuesByAssigneeId(userId);

    	return ResponseEntity.ok(issues);
    }
    }
    

