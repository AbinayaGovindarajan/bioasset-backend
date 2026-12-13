package com.bioasset.bioassetbackend.Controller;
import com.bioasset.bioassetbackend.Dto.DeviceDTO;
import com.bioasset.bioassetbackend.Dto.ServiceRecordDTO;
import com.bioasset.bioassetbackend.Service.DeviceService;
import com.bioasset.bioassetbackend.Service.MaintenanceService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")

public class MaintenanceController {
	 private final DeviceService deviceService;
	    private final MaintenanceService maintenanceService;

	    public MaintenanceController(DeviceService deviceService, MaintenanceService maintenanceService) {
	        this.deviceService = deviceService;
	        this.maintenanceService = maintenanceService;
	    }

	    @GetMapping("/maintenance")
	    public List<DeviceDTO> getMaintenanceList(@RequestParam Long hospitalId) {
	        return deviceService.getMaintenanceList(hospitalId);
	    }

	    @PostMapping("/devices/{deviceId}/service")
	    public ServiceRecordDTO markServiced(@PathVariable Long deviceId,
	                                         @Valid @RequestBody ServiceRecordDTO dto) {
	        return maintenanceService.markServiced(deviceId, dto);
	    }

	    @GetMapping("/audit-logs")
	    public List<ServiceRecordDTO> getAuditLogs(@RequestParam Long hospitalId) {
	        return maintenanceService.getAuditLogs(hospitalId);
	    }
}
