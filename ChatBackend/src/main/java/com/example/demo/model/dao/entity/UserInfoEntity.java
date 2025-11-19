package com.example.demo.model.dao.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection="users")
public class UserInfoEntity {
	
	@Id
	private String id;
	private String name;
	private String email;
	private String password;
	private String avatar;

}
