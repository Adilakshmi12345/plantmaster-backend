package com.techpixe.plantmaster.service;

import org.springframework.http.ResponseEntity;

import com.techpixe.plantmaster.dto.LoginRequest;
import com.techpixe.plantmaster.entity.User;

public interface UserService {

	ResponseEntity<?> login(LoginRequest loginRequest);

}
