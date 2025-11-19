package com.example.demo.model.dao;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.dao.entity.UserInfoEntity;

@Repository
public interface UserInfoDao extends MongoRepository<UserInfoEntity,String> {
	// get user by email
	UserInfoEntity findByEmail(String email);
}
