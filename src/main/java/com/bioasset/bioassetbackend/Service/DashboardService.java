package com.bioasset.bioassetbackend.Service;

import com.bioasset.bioassetbackend.Dto.DashboardDTO;


public interface DashboardService {

	 DashboardDTO getDashboard(Long hospitalId);
	 
}
