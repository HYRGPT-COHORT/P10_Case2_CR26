package com.deloitte.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deloitte.entity.User;

public interface UserRepository extends JpaRepository<User,Integer>{
	
	User findByEmail(String email);
	

	boolean existsByEmail(String email);
	
	User findByEmailAndPassword(String email,String password);

}
