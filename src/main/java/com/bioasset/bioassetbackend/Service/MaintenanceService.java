package com.bioasset.bioassetbackend.Service;
import com.bioasset.bioassetbackend.Dto.ServiceRecordDTO;
import java.util.List;

public interface MaintenanceService {

	 ServiceRecordDTO markServiced(Long deviceId, ServiceRecordDTO dto);
	    List<ServiceRecordDTO> getAuditLogs(Long hospitalId);
	    
}
