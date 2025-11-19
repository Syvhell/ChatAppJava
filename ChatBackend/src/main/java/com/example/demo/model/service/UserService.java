package com.example.demo.model.service;

import com.example.demo.model.modeldto.ModelUserDto;

public interface UserService {
	
	// get user by email
	ModelUserDto getUserByEmail(String email);
	
}
