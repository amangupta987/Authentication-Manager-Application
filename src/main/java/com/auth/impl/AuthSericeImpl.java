package com.auth.impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.auth.dtos.UserDto;
import com.auth.service.AuthService;
import com.auth.service.UserService;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class AuthSericeImpl implements AuthService {

	private final UserService userService;
	private final PasswordEncoder passwordEncoder;
	@Override
	public UserDto registerUser(UserDto userDto) {
		
		userDto.setPassword(passwordEncoder.encode(userDto.getPassword()));
		UserDto userDto1 = userService.createUser(userDto);
		return userDto1;
	}

}
