package com.auth.service;

import com.auth.dtos.UserDto;


public interface UserService {

	//get all user
	Iterable<UserDto> getAllUsers();	
	//craete user
	UserDto createUser(UserDto userDto);
	
	//get user by email
	UserDto getUserByEmail(String email);
	
	
	
	//update user
	UserDto updateUser(UserDto userDto , String email);
	
	//delete user
	void deleteUser(String email);
}
