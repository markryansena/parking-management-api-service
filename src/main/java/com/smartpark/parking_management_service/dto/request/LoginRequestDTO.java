package com.smartpark.parking_management_service.dto.request;

import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import com.fasterxml.jackson.annotation.JsonProperty;

@Getter
@Setter
@AllArgsConstructor
public class LoginRequestDTO {
	
	@JsonProperty("username")
    private String username;

    @JsonProperty("password")
    private String password;
	
	public LoginRequestDTO() {		
	}

}
