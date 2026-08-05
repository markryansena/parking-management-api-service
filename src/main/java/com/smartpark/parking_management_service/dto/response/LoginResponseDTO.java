package com.smartpark.parking_management_service.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;


@Getter
@Setter
@AllArgsConstructor
public class LoginResponseDTO {

    @JsonProperty("token")
    private String token;
    
    public LoginResponseDTO() {
    }

}


