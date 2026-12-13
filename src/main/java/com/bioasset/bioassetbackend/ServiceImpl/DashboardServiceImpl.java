package com.bioasset.bioassetbackend.ServiceImpl;
import com.bioasset.bioassetbackend.Dto.DashboardDTO;
import com.bioasset.bioassetbackend.Modal.DeviceStatus;
import com.bioasset.bioassetbackend.Repository.DeviceRepository;
import com.bioasset.bioassetbackend.Service.DashboardService;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service
public class DashboardServiceImpl implements DashboardService {

	 private final DeviceRepository deviceRepository;

	    public DashboardServiceImpl(DeviceRepository deviceRepository) {
	        this.deviceRepository = deviceRepository;
	    }

	    @Override
	    public DashboardDTO getDashboard(Long hospitalId) {
	        LocalDate today = LocalDate.now();
	        return new DashboardDTO(
	                deviceRepository.countByHospitalId(hospitalId),
	                deviceRepository.countByHospitalIdAndStatus(hospitalId, DeviceStatus.ACTIVE),
	                deviceRepository.countByHospitalIdAndNextDueDateBetween(hospitalId, today, today.plusDays(7)),
	                deviceRepository.countByHospitalIdAndNextDueDateBefore(hospitalId, today)
	        );
	    }
	}

