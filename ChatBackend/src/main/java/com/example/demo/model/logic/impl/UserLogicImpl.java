package com.example.demo.model.logic.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.dao.UserInfoDao;
import com.example.demo.model.dao.entity.UserInfoEntity;
import com.example.demo.model.logic.UserLogic;

@Service
public class UserLogicImpl implements UserLogic{
	
	// import UserInfoDao
	@Autowired
	private UserInfoDao userInfoDao;

	@Override
	public UserInfoEntity getUserByEmail(String email) {
		// instantiate UserInfoEntity
		UserInfoEntity resultSet = userInfoDao.findByEmail(email);
		// TODO Auto-generated method stub
		return resultSet;
	}

}
