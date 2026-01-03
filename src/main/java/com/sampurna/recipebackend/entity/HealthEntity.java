package com.sampurna.recipebackend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class HealthEntity {

    @Id
    @GeneratedValue
    private Long id;
    private String serviceName;
    private String status;

    public HealthEntity(){

    }

    public Long getId() {
        return id;
    }
    public String getServiceName() {
        return serviceName;
    }
    public String getStatus() {
        return status;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}