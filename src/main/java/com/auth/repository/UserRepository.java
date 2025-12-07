package com.auth.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.auth.entity.UserE;

public interface UserRepository extends JpaRepository<UserE, String> {

	Optional<UserE> findByEmail(String email);
	
	boolean existsByEmail(String email);
}
