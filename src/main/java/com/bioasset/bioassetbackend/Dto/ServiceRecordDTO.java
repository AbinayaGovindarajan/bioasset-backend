package com.bioasset.bioassetbackend.Dto;
import com.bioasset.bioassetbackend.Modal.ServiceType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;

@Data
public class ServiceRecordDTO {
	 private Long id;
	    private Long deviceId;
	    private String deviceName;
	    @NotNull private LocalDate serviceDate;
	    @NotNull private ServiceType serviceType;
	    private String technician;
	    private String notes;
	    private LocalDate nextDueDate;
}
