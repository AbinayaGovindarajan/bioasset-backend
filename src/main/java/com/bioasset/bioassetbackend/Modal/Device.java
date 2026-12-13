package com.bioasset.bioassetbackend.Modal;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "device")
public class Device {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(name = "hospital_id")
	    private Long hospitalId;

	    private String name;
	    private String brand;
	    private String model;

	    @Column(name = "serial_no")
	    private String serialNo;

	    private String department;

	    @Enumerated(EnumType.STRING)
	    @Column(name = "risk_level")
	    private RiskLevel riskLevel;

	    @Column(name = "service_interval_days")
	    private Integer serviceIntervalDays;

	    @Column(name = "last_service_date")
	    private LocalDate lastServiceDate;

	    @Column(name = "next_due_date")
	    private LocalDate nextDueDate;

	    @Enumerated(EnumType.STRING)
	    private DeviceStatus status;

	    @Column(name = "created_at", insertable = false, updatable = false)
	    private LocalDateTime createdAt;
}
