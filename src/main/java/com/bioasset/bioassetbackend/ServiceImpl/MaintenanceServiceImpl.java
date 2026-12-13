package com.bioasset.bioassetbackend.ServiceImpl;

import com.bioasset.bioassetbackend.Dto.ServiceRecordDTO;
import com.bioasset.bioassetbackend.Modal.Device;
import com.bioasset.bioassetbackend.Modal.DeviceStatus;
import com.bioasset.bioassetbackend.Modal.ServiceRecord;
import com.bioasset.bioassetbackend.Repository.DeviceRepository;
import com.bioasset.bioassetbackend.Repository.ServiceRecordRepository;
import com.bioasset.bioassetbackend.Service.MaintenanceService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service

public class MaintenanceServiceImpl implements MaintenanceService  {

	  private final DeviceRepository deviceRepository;
	    private final ServiceRecordRepository serviceRecordRepository;

	    public MaintenanceServiceImpl(DeviceRepository deviceRepository,
	                                  ServiceRecordRepository serviceRecordRepository) {
	        this.deviceRepository = deviceRepository;
	        this.serviceRecordRepository = serviceRecordRepository;
	    }

	    @Override
	    @Transactional
	    public ServiceRecordDTO markServiced(Long deviceId, ServiceRecordDTO dto) {
	        Device device = deviceRepository.findById(deviceId)
	                .orElseThrow(() -> new IllegalArgumentException("Device not found"));

	        int interval = device.getServiceIntervalDays() != null ? device.getServiceIntervalDays() : 180;

	        ServiceRecord record = new ServiceRecord();
	        record.setDeviceId(deviceId);
	        record.setServiceDate(dto.getServiceDate());
	        record.setServiceType(dto.getServiceType());
	        record.setTechnician(dto.getTechnician());
	        record.setNotes(dto.getNotes());
	        record.setNextDueDate(dto.getServiceDate().plusDays(interval));
	        ServiceRecord saved = serviceRecordRepository.save(record);

	        // device update -> Green Tick
	        device.setLastServiceDate(dto.getServiceDate());
	        device.setNextDueDate(saved.getNextDueDate());
	        device.setStatus(DeviceStatus.ACTIVE);
	        deviceRepository.save(device);

	        return toDTO(saved, device.getName());
	    }

	    @Override
	    public List<ServiceRecordDTO> getAuditLogs(Long hospitalId) {
	        Map<Long, String> deviceNames = deviceRepository.findByHospitalId(hospitalId).stream()
	                .collect(Collectors.toMap(Device::getId, Device::getName));

	        return serviceRecordRepository.findAllByHospital(hospitalId).stream()
	                .map(r -> toDTO(r, deviceNames.get(r.getDeviceId())))
	                .toList();
	    }

	    private ServiceRecordDTO toDTO(ServiceRecord r, String deviceName) {
	        ServiceRecordDTO dto = new ServiceRecordDTO();
	        dto.setId(r.getId());
	        dto.setDeviceId(r.getDeviceId());
	        dto.setDeviceName(deviceName);
	        dto.setServiceDate(r.getServiceDate());
	        dto.setServiceType(r.getServiceType());
	        dto.setTechnician(r.getTechnician());
	        dto.setNotes(r.getNotes());
	        dto.setNextDueDate(r.getNextDueDate());
	        return dto;
	    }
	}
	

