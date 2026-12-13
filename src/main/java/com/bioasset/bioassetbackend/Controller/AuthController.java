package com.bioasset.bioassetbackend.Controller;

import com.bioasset.bioassetbackend.Dto.HospitalRegisterDTO;
import com.bioasset.bioassetbackend.Dto.HospitalResponseDTO;
import com.bioasset.bioassetbackend.Dto.LoginDTO;
import com.bioasset.bioassetbackend.Service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")

public class AuthController {

	 private final AuthService authService;

	    public AuthController(AuthService authService) {
	        this.authService = authService;
	    }

	    @PostMapping("/register")
	    public HospitalResponseDTO register(@Valid @RequestBody HospitalRegisterDTO dto) {
	        return authService.register(dto);
	    }

	    @PostMapping("/login")
	    public HospitalResponseDTO login(@Valid @RequestBody LoginDTO dto) {
	        return authService.login(dto);
	    }
	}
	

