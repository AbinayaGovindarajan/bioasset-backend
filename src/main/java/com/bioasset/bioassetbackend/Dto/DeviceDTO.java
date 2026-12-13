package com.bioasset.bioassetbackend.Dto;
import com.bioasset.bioassetbackend.Modal.DeviceStatus;
import com.bioasset.bioassetbackend.Modal.RiskLevel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;

@Data
public class DeviceDTO {
	 private Long id;
	    @NotNull private Long hospitalId;
	    @NotBlank private String name;
	    @NotBlank private String brand;
	    private String model;
	    @NotBlank private String serialNo;
	    private String department;
	    @NotNull private RiskLevel riskLevel;
	    private Integer serviceIntervalDays;
	    private LocalDate lastServiceDate;
	    private LocalDate nextDueDate;
	    private DeviceStatus status;
	    private String dueStatus;
}
