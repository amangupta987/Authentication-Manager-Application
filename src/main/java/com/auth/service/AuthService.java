package com.auth.service;

import com.auth.dtos.UserDto;

public interface AuthService {
	
	UserDto registerUser(UserDto userDto);
}
