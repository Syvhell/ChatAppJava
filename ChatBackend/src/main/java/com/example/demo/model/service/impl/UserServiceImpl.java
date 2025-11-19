package com.example.demo.model.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.dao.entity.UserInfoEntity;
import com.example.demo.model.logic.UserLogic;
import com.example.demo.model.modeldto.ModelUserDto;
import com.example.demo.model.service.UserService;

@Service
public class UserServiceImpl implements UserService {
	
	// import logic
	@Autowired 
	private UserLogic userLogic;
	
	@Override
	public ModelUserDto getUserByEmail(String email) {
		// instantiate ModelUserDto
		ModelUserDto outDto = new ModelUserDto();
		
		// get userInfo
		UserInfoEntity userInfo = userLogic.getUserByEmail(email);
		
		// map the user info to ModelUserDto but check first always
		if(userInfo != null) {
			// set data to outDto
			outDto.setId(userInfo.getId());
			outDto.setName(userInfo.getName());
			outDto.setEmail(userInfo.getEmail());
			outDto.setAvatar(userInfo.getAvatar());
			outDto.setPassword(userInfo.getPassword());
		}
		
		// return
		return outDto;
	}

}
