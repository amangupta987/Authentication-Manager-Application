package com.auth.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.auth.dtos.UserDto;
import com.auth.service.UserService;

import lombok.RequiredArgsConstructor;
@RequiredArgsConstructor
@RestController
@RequestMapping("api/v1/users")
public class UserController {

	private final UserService userService;
	
	@GetMapping
	public ResponseEntity<Iterable<UserDto>> getAllUsers(){
		return ResponseEntity.status(HttpStatus.OK)
				.body(userService.getAllUsers());
	}
	
	@PostMapping
	public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto){
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(userService.createUser(userDto));
	}
	
	
	@GetMapping("/email/{email}")
	public ResponseEntity<UserDto> findUserByEmail(@PathVariable String email){
		return ResponseEntity.status(HttpStatus.OK)
				.body(userService.getUserByEmail(email));
	}
	
	@DeleteMapping("/email/{email}")
	public ResponseEntity<UserDto> deleteUser(@PathVariable String email){
		userService.deleteUser(email);
		return new ResponseEntity<UserDto>(HttpStatus.NO_CONTENT);
	}
	
	@PutMapping("email/{email}")
	public ResponseEntity<UserDto> updateUser(@PathVariable String email , @RequestBody UserDto userDto){
		return ResponseEntity.ok(userService.updateUser(userDto, email));
	}
	
	
	
}

