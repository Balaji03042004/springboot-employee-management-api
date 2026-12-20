package com.javacodingjourney.springboot_learning.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

// we'll use an in-memory user. first
//implements UserDetailsService	Implements Spring Security's interface.
@Service
public class CustomUserDetailsService  implements UserDetailsService{
    
	
	//loadUserByUsername()	Loads the requested user
	private final PasswordEncoder passwordEncoder;
	private final String encodedPassword;

	public CustomUserDetailsService(PasswordEncoder passwordEncoder) {
	    this.passwordEncoder = passwordEncoder;
	    this.encodedPassword = passwordEncoder.encode("password123");
	}
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
	{
		//UsernameNotFoundException	Thrown when the user doesn't exist.
		if(!username.equals("balaji"))
		{
			throw new UsernameNotFoundException("User not Found:"+ username);
			
		}
		//User.withUsername()	Creates a Spring Security user
		//".password(""{noop}password123"")"	Uses a plain-text password for learning only.
		// ".roles(""ADMIN"")"	Assigns ADMIN role.
		//.build()	Creates the UserDetails object.
		//{noop} means no password encoding
		
		return User.withUsername("balaji").password(encodedPassword).roles("ADMIN").build();
	}
}
