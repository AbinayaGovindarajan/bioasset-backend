package com.bioasset.bioassetbackend.Controller;
import com.bioasset.bioassetbackend.Dto.DashboardDTO;
import com.bioasset.bioassetbackend.Service.DashboardService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")

public class DashboardController {

	private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping
    public DashboardDTO getDashboard(@RequestParam Long hospitalId) {
        return dashboardService.getDashboard(hospitalId);
    }
    
}
