package com.sampurna.recipebackend.repository;

import org.springframework.stereotype.Repository;

@Repository
abstract public class InMemoryHealthRepository implements HealthRepository {
    public String getServiceName(String serviceName) {
        if (serviceName.equals("auth-service")) {
            return "DOWN";
        }
        else{
            return "UP";
        }
    }
}
