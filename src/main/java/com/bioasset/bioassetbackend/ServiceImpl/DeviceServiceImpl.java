package com.bioasset.bioassetbackend.ServiceImpl;

import com.bioasset.bioassetbackend.Dto.DeviceDTO;
import com.bioasset.bioassetbackend.Modal.Device;
import com.bioasset.bioassetbackend.Modal.DeviceStatus;
import com.bioasset.bioassetbackend.Repository.DeviceRepository;
import com.bioasset.bioassetbackend.Service.DeviceService;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

@Service

public class DeviceServiceImpl  implements DeviceService {
	 private final DeviceRepository deviceRepository;

	    public DeviceServiceImpl(DeviceRepository deviceRepository) {
	        this.deviceRepository = deviceRepository;
	    }

	    @Override
	    public List<DeviceDTO> getDevices(Long hospitalId, String sortBy) {
	        Comparator<Device> byDue = Comparator.comparing(Device::getNextDueDate,
	                Comparator.nullsLast(Comparator.naturalOrder()));

	        Comparator<Device> comparator = "department".equalsIgnoreCase(sortBy)
	                ? Comparator.comparing(Device::getDepartment, Comparator.nullsLast(Comparator.naturalOrder()))
	                        .thenComparing(byDue)
	                : Comparator.comparing(Device::getRiskLevel).thenComparing(byDue);   // HIGH → MEDIUM → LOW

	        return deviceRepository.findByHospitalId(hospitalId).stream()
	                .sorted(comparator)
	                .map(this::toDTO)
	                .toList();
	    }

	    @Override
	    public List<DeviceDTO> getMaintenanceList(Long hospitalId) {
	        return deviceRepository.findByHospitalIdOrderByNextDueDateAsc(hospitalId).stream()
	                .map(this::toDTO)
	                .toList();
	    }

	    @Override
	    public DeviceDTO addDevice(DeviceDTO dto) {
	        if (deviceRepository.existsByHospitalIdAndSerialNo(dto.getHospitalId(), dto.getSerialNo())) {
	            throw new IllegalArgumentException("Serial number already exists for this hospital");
	        }
	        Device d = toEntity(dto);

	        if (d.getServiceIntervalDays() == null) d.setServiceIntervalDays(180);
	        if (d.getStatus() == null) d.setStatus(DeviceStatus.ACTIVE);
	        if (d.getNextDueDate() == null) {
	            LocalDate base = d.getLastServiceDate() != null ? d.getLastServiceDate() : LocalDate.now();
	            d.setNextDueDate(base.plusDays(d.getServiceIntervalDays()));
	        }
	        return toDTO(deviceRepository.save(d));
	    }

	    private String dueStatus(LocalDate due) {
	        if (due == null) return "OK";
	        LocalDate today = LocalDate.now();
	        if (due.isBefore(today)) return "OVERDUE";
	        if (!due.isAfter(today.plusDays(7))) return "DUE_SOON";
	        return "OK";
	    }

	    private DeviceDTO toDTO(Device d) {
	        DeviceDTO dto = new DeviceDTO();
	        dto.setId(d.getId());
	        dto.setHospitalId(d.getHospitalId());
	        dto.setName(d.getName());
	        dto.setBrand(d.getBrand());
	        dto.setModel(d.getModel());
	        dto.setSerialNo(d.getSerialNo());
	        dto.setDepartment(d.getDepartment());
	        dto.setRiskLevel(d.getRiskLevel());
	        dto.setServiceIntervalDays(d.getServiceIntervalDays());
	        dto.setLastServiceDate(d.getLastServiceDate());
	        dto.setNextDueDate(d.getNextDueDate());
	        dto.setStatus(d.getStatus());
	        dto.setDueStatus(dueStatus(d.getNextDueDate()));
	        return dto;
	    }

	    private Device toEntity(DeviceDTO dto) {
	        Device d = new Device();
	        d.setHospitalId(dto.getHospitalId());
	        d.setName(dto.getName());
	        d.setBrand(dto.getBrand());
	        d.setModel(dto.getModel());
	        d.setSerialNo(dto.getSerialNo());
	        d.setDepartment(dto.getDepartment());
	        d.setRiskLevel(dto.getRiskLevel());
	        d.setServiceIntervalDays(dto.getServiceIntervalDays());
	        d.setLastServiceDate(dto.getLastServiceDate());
	        d.setNextDueDate(dto.getNextDueDate());
	        d.setStatus(dto.getStatus());
	        return d;
	    }
	}
	
	
