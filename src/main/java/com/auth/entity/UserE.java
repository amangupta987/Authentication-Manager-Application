package com.auth.entity;

import java.time.Instant;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder


@Entity
@Table(name ="users")
public class UserE implements UserDetails {
	
	@Id
	@Column(name = "user_email")
	private String email;
	@NotNull
	@Column(name = "user_password")
	private String password;
	
	private String name;
	
	private boolean enable =true;
	
	private Instant createdAt = Instant.now();
	private Instant updatedAt = Instant.now();
	
	@Enumerated(EnumType.STRING)
	private Provider provider = Provider.LOCAL;
	
	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(name="user_roles" , 
	joinColumns = @JoinColumn(name = "user_email") , 
	inverseJoinColumns = @JoinColumn(name = "role_id"))
	private Set<Role> roles = new HashSet<>();
	
	@PrePersist
	protected void onCreate() {
		Instant now =Instant.now();
		if(createdAt == null) createdAt =now;
			updatedAt =now;
		}
	
	
	@PreUpdate
	protected void onUpdate() {
		updatedAt = Instant.now();
	
	
	}


	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		
		return roles
				.stream()
				.map(role -> new SimpleGrantedAuthority(role.getName()))
				.toList();
	}


	@Override
	public String getUsername() {

		return this.email;
	}
	@Override
	public boolean isEnabled() {
		return this.enable;
	}


	
	
}
