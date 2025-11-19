package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.controller.webdto.UserWebDto;
import com.example.demo.model.modeldto.ModelUserDto;
import com.example.demo.model.service.UserService;

@RestController
public class LoginController {
	
	//Import userService
	@Autowired
	private UserService userService;
	
	@GetMapping("/login")
	public UserWebDto loginApi() {
		
		// instantiate UserWebDto
		UserWebDto outDto = new UserWebDto();
		// get information
		ModelUserDto resultDto = userService.getUserByEmail("syvhell@example.com");
		
		if(resultDto != null) {
			// map to webDto
			outDto.setId(resultDto.getId());
			outDto.setName(resultDto.getName());
			outDto.setEmail(resultDto.getEmail());
			outDto.setAvatar(resultDto.getAvatar());
			outDto.setPassword(resultDto.getPassword());
		}
		
		return outDto;
	};

}
