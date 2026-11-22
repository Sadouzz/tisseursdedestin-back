package com.maister.tisseursdedestin.features.dashboard.service;

import com.maister.tisseursdedestin.features.dashboard.dto.response.EcoleDashboardResponse;
import com.maister.tisseursdedestin.features.dashboard.dto.response.FondationDashboardResponse;
import com.maister.tisseursdedestin.features.dashboard.dto.response.IntervenantDashboardResponse;
import com.maister.tisseursdedestin.features.dashboard.dto.response.MeceneDashboardResponse;

public interface DashboardService {
    FondationDashboardResponse getFondationDashboard();
    EcoleDashboardResponse getEcoleDashboard(String email);
    IntervenantDashboardResponse getIntervenantDashboard(String email);
    MeceneDashboardResponse getMeceneDashboard();
}
