package com.bioasset.bioassetbackend.Controller;
import com.bioasset.bioassetbackend.Dto.DeviceDTO;
import com.bioasset.bioassetbackend.Service.DeviceService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/devices")
@CrossOrigin(origins = "*") 

public class DeviceController {
	 private final DeviceService deviceService;

	    public DeviceController(DeviceService deviceService) {
	        this.deviceService = deviceService;
	    }

	    @GetMapping
	    public List<DeviceDTO> getDevices(@RequestParam Long hospitalId,
	                                      @RequestParam(defaultValue = "risk") String sortBy) {
	        return deviceService.getDevices(hospitalId, sortBy);
	    }

	    @PostMapping
	    public DeviceDTO addDevice(@Valid @RequestBody DeviceDTO dto) {
	        return deviceService.addDevice(dto);
	    }
}
