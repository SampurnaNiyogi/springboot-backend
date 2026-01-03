package com.sampurna.recipebackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class HealthRequest {

    //No argument constructor
    public HealthRequest(){

    }

    //Declare the variables
    @NotBlank
    private String serviceName;
    @NotNull
    private String status;

    //Getters
    public String getServiceName(){
        return serviceName;
    }
    public String getStatus(){
        return status;
    }

    //Setter
    public void setServiceName(String serviceName){
        this.serviceName = serviceName;
    }
    public void setStatus(String status){
        this.status = status;
    }
}