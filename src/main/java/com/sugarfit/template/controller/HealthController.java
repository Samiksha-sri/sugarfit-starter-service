package com.sugarfit.template.controller;

import com.sugarfit.template.service.HealthStatusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health")
@Validated
public class HealthController {

    @Autowired
    public HealthStatusService healthStatusService;

   @GetMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public String getHealthStatus() {

    return healthStatusService.getHealthStatus().toString();

    }
}
