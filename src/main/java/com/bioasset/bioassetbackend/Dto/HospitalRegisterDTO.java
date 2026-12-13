package com.bioasset.bioassetbackend.Dto;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class HospitalRegisterDTO {
	 @NotBlank private String name;
	    private String address;
	    private String city;
	    @NotBlank private String chiefBmeName;
	    @NotBlank @Pattern(regexp = "^@[A-Za-z0-9_]{3,29}$", message = "Handle must start with @ (3-29 letters/numbers/_)")
	    private String handle;
	    @NotBlank @Email private String email;
	    @NotBlank @Size(min = 6) private String password;
}
