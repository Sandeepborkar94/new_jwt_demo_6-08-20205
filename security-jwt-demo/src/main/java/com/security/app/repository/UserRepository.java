package com.security.app.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.security.app.entity.User;

public interface UserRepository extends JpaRepository<User, Long> 
{
	// Method to find a user by email
	// This method will be used to load user details during authentication
	Optional<User> findByEmail(String email);
}