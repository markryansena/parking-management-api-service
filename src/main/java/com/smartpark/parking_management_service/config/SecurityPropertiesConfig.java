package com.smartpark.parking_management_service.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "smartpark.security")
@Setter
@Getter
public class SecurityPropertiesConfig {
	
	private String username;
	
	private String password;	
	
	public SecurityPropertiesConfig() {}
}
