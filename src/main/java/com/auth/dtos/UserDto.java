package com.auth.dtos;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

import com.auth.entity.Provider;
import com.auth.entity.Role;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {
		private Long id;
		private String email;
		private String password;
		private String name;
		
		private boolean enable =true;
		
		private Instant createdAt = Instant.now();
		private Instant updatedAt = Instant.now();
		
		private Provider provider = Provider.LOCAL;
	
		private Set<RoleDto> roles = new HashSet<>();
		
}
