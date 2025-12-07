package com.auth.impl;

import org.apache.catalina.User;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.auth.dtos.UserDto;
import com.auth.entity.Provider;
import com.auth.entity.UserE;
import com.auth.repository.UserRepository;
import com.auth.service.UserService;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

	private final UserRepository userRepo;
	private final ModelMapper modelMapper;
	@Override
	public Iterable<UserDto> getAllUsers() {
		
		return userRepo.findAll()
				.stream()
				.map(user -> modelMapper.map(user, UserDto.class))
				.toList();
	}

	@Override
	public UserDto createUser(UserDto userDto) {
		if(userDto.getEmail() == null|| userDto.getEmail().isBlank()) {
			throw new IllegalArgumentException("Email is required");
		}
		
		if(userRepo.existsByEmail(userDto.getEmail())) {
			throw new IllegalArgumentException("Email already exists");
		}
		
		UserE user = modelMapper.map(userDto, UserE.class);
		user.setProvider(userDto.getProvider() !=null ? userDto.getProvider() : Provider.LOCAL);
		
		UserE savedUser = userRepo.save(user);
		return modelMapper.map(savedUser, UserDto.class);
	}

	@Override
	public UserDto getUserByEmail(String email) {
		UserE user = userRepo.findByEmail(email)
				.orElseThrow(() -> new IllegalArgumentException("user not found with given email"));
		
		return modelMapper.map(user, UserDto.class);
	}

	

	@Override
	public UserDto updateUser(UserDto userDto, String email) {
		UserE existingUser = userRepo.findByEmail(email)
				.orElseThrow(()-> new IllegalArgumentException("user not found"));
		
		existingUser.setPassword(userDto.getPassword());
		existingUser.setName(userDto.getName());
		existingUser.setProvider(userDto.getProvider());
		
		UserE UpdateUser = userRepo.save(existingUser);
		return modelMapper.map(UpdateUser, UserDto.class);
	}

	@Override
	public void deleteUser(String email) {
		UserE user =userRepo.findByEmail(email)
				.orElseThrow(()-> new IllegalArgumentException("email not found"));
		userRepo.delete(user);
	}

}
