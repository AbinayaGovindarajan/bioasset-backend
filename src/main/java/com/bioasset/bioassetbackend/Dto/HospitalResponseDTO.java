package com.bioasset.bioassetbackend.Dto;
import lombok.Data;

@Data
public class HospitalResponseDTO {
	 private Long id;
	    private String name;
	    private String city;
	    private String chiefBmeName;
	    private String handle;
	    private String email;
	    private String address;
}
