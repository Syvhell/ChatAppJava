package com.example.demo.model.logic;

import com.example.demo.model.dao.entity.UserInfoEntity;

public interface UserLogic {
	
	// get user by email
	UserInfoEntity getUserByEmail(String email);
}
