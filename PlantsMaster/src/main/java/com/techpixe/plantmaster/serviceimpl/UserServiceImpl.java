package com.techpixe.plantmaster.serviceimpl;

import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.techpixe.plantmaster.dto.LoginRequest;
import com.techpixe.plantmaster.entity.User;
import com.techpixe.plantmaster.repository.UserRepository;
import com.techpixe.plantmaster.service.UserService;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	UserRepository userRepository;
	
	BCryptPasswordEncoder byBCryptPasswordEncoder = new BCryptPasswordEncoder();
	
	  public ResponseEntity<?> login(LoginRequest request) {
	        Optional<User> userOptional = userRepository.findByEmail(request.getUsernameOrEmail());

	        if (userOptional.isEmpty()) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                    .body(Map.of("message", "User not found", "status", 404));
	        }

	        User user = userOptional.get();
	        if (!byBCryptPasswordEncoder.matches(request.getPassword(), user.getPassword())) {
	            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
	                    .body(Map.of("message", "Invalid credentials", "status", 401));
	        }

	        return ResponseEntity.ok(user);
	    }

	
	

}
