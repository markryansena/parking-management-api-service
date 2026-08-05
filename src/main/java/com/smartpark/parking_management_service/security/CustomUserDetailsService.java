package com.smartpark.parking_management_service.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.smartpark.parking_management_service.config.SecurityPropertiesConfig;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final PasswordEncoder passwordEncoder;
    
	private final SecurityPropertiesConfig securityPropertiesConfig;

    public CustomUserDetailsService(PasswordEncoder passwordEncoder, 
    		SecurityPropertiesConfig securityPropertiesConfig) {
        this.passwordEncoder = passwordEncoder;
        this.securityPropertiesConfig = securityPropertiesConfig;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        if (!securityPropertiesConfig.getUsername().equals(username)) {

            throw new UsernameNotFoundException(
                    "User not found: " + username);

        }

        return User.builder()
                .username(securityPropertiesConfig.getUsername())
                .password(passwordEncoder.encode(securityPropertiesConfig.getPassword()))
                .roles("ADMIN")
                .build();
    }

}
