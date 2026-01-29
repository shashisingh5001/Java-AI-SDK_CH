package com.sdkintegration.service;

import java.io.IOException;
import java.util.List;


import org.springframework.stereotype.Service;
import org.springframework.ui.ModelMap;

import com.sdkintegration.model.dataobject.UserDO;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface UserService {

	//Result CreateUser(UserDO userdo);

	List<UserDO> getAllusers();

	//Result getUser(String userId);

	void saveUser(UserDO user);

	void deleteUserById(String id);

	void doPost(HttpServletRequest request, HttpServletResponse response);
	
}