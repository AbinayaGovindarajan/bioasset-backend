package com.bioasset.bioassetbackend.Service;

import com.bioasset.bioassetbackend.Dto.DeviceDTO;
import java.util.List;

public interface DeviceService {
	List<DeviceDTO> getDevices(Long hospitalId, String sortBy);   // "risk" or "department"
    List<DeviceDTO> getMaintenanceList(Long hospitalId);          // nearest due first
    DeviceDTO addDevice(DeviceDTO dto);
}
