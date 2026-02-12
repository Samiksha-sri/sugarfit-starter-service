package com.sugarfit.template.service;

import com.sugarfit.template.model.HealthStatus;
import org.springframework.stereotype.Service;

@Service
public class HealthStatusServiceImpl implements HealthStatusService{
    @Override
    public HealthStatus getHealthStatus() {
      //TODO: based on server condition, add logic to reflect app's health
        return HealthStatus.UP;
    }
}
