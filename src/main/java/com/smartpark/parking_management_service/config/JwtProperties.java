package com.smartpark.parking_management_service.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Getter;
import lombok.Setter;

@ConfigurationProperties(prefix = "jwt")
@Setter
@Getter
public class JwtProperties {

    /**
     * Secret key used to sign the JWT.
     */
    private String secret;

    /**
     * Token expiration in milliseconds.
     */
    private long expiration;
    
    public JwtProperties() {
    }

}
