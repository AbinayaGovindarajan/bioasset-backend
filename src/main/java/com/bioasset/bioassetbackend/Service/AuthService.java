package com.bioasset.bioassetbackend.Service;

import com.bioasset.bioassetbackend.Dto.HospitalRegisterDTO;
import com.bioasset.bioassetbackend.Dto.HospitalResponseDTO;
import com.bioasset.bioassetbackend.Dto.LoginDTO;

public interface AuthService {
	
	 HospitalResponseDTO register(HospitalRegisterDTO dto);
	    HospitalResponseDTO login(LoginDTO dto);

}
