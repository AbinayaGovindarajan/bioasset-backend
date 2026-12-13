package com.bioasset.bioassetbackend.Dto;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DashboardDTO {
	private long total;
    private long active;
    private long dueSoon;   
    private long overdue; 
}
