package com.sampurna.recipebackend.controller;

import com.sampurna.recipebackend.dto.HealthRequest;
import com.sampurna.recipebackend.service.HealthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HealthController {

    final HealthService healthService;
    public HealthController(HealthService healthService) {
        this.healthService = healthService;
    }

    @GetMapping("/health")
    public Map<String,String> healthCheck(){
        Map<String,String> map = new HashMap<>();
        map.put("status", "UP");
        return map;
    }

    @PostMapping("/health")
    public Map<String,Object> healthCheck(@Valid @RequestBody HealthRequest healthRequest){
        healthService.checkHealth(healthRequest);
        Map<String,Object> map = new HashMap<>();
        String status = healthRequest.getStatus();
        String serviceName = healthRequest.getServiceName();
        map.put("received", true);
        map.put("service", serviceName);
        map.put("status", status);
        return map;
    }
}