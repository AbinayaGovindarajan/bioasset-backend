package com.bioasset.bioassetbackend.ServiceImpl;

import com.bioasset.bioassetbackend.Dto.HospitalRegisterDTO;
import com.bioasset.bioassetbackend.Dto.HospitalResponseDTO;
import com.bioasset.bioassetbackend.Dto.LoginDTO;
import com.bioasset.bioassetbackend.Modal.Hospital;
import com.bioasset.bioassetbackend.Repository.HospitalRepository;
import com.bioasset.bioassetbackend.Service.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service

public class AuthServiceImpl implements AuthService {
	
	  private final HospitalRepository hospitalRepository;
	    private final PasswordEncoder passwordEncoder;

	    public AuthServiceImpl(HospitalRepository hospitalRepository, PasswordEncoder passwordEncoder) {
	        this.hospitalRepository = hospitalRepository;
	        this.passwordEncoder = passwordEncoder;
	    }

	    @Override
	    public HospitalResponseDTO register(HospitalRegisterDTO dto) {
	        if (hospitalRepository.existsByEmail(dto.getEmail())) {
	            throw new IllegalArgumentException("Email already registered");
	        }
	        if (hospitalRepository.existsByHandle(dto.getHandle())) {
	            throw new IllegalArgumentException("Handle already taken");
	        }
	        Hospital h = new Hospital();
	        h.setName(dto.getName());
	        h.setAddress(dto.getAddress());
	        h.setCity(dto.getCity());
	        h.setChiefBmeName(dto.getChiefBmeName());
	        h.setHandle(dto.getHandle());
	        h.setEmail(dto.getEmail());
	        h.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
	        return toResponse(hospitalRepository.save(h));
	    }

	    @Override
	    public HospitalResponseDTO login(LoginDTO dto) {
	        Hospital h = hospitalRepository.findByEmail(dto.getEmail())
	                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));
	        if (!passwordEncoder.matches(dto.getPassword(), h.getPasswordHash())) {
	            throw new IllegalArgumentException("Invalid email or password");
	        }
	        return toResponse(h);
	    }

	    private HospitalResponseDTO toResponse(Hospital h) {
	        HospitalResponseDTO r = new HospitalResponseDTO();
	        r.setId(h.getId());
	        r.setName(h.getName());
	        r.setCity(h.getCity());
	        r.setChiefBmeName(h.getChiefBmeName());
	        r.setHandle(h.getHandle());
	        r.setEmail(h.getEmail());
	        r.setAddress(h.getAddress());
	        return r;
	    } 
}
