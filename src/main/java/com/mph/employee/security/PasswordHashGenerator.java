package com.mph.employee.security;


import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class PasswordHashGenerator implements CommandLineRunner {
	
	 private final PasswordEncoder passwordEncoder;

	 public PasswordHashGenerator(PasswordEncoder passwordEncoder)
	 {
	    this.passwordEncoder = passwordEncoder;
	 }

	    @Override
	    public void run(String... args) throws Exception {
	        String encoded = passwordEncoder.encode("admin123");
	        System.out.println("BCrypt hash for admin123: " + encoded);
	    }
}
