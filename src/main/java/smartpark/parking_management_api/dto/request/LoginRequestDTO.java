package smartpark.parking_management_api.dto.request;

import lombok.Getter;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonProperty;

@Getter
@Setter
public class LoginRequestDTO {

    @JsonProperty("username")
    private String username;

    @JsonProperty("password")
    private String password;

}
