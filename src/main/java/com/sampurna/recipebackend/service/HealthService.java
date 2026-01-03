package com.sampurna.recipebackend.service;

import com.sampurna.recipebackend.entity.HealthEntity;
import com.sampurna.recipebackend.exception.ServiceDownException;
import com.sampurna.recipebackend.repository.HealthRepository;
import org.springframework.stereotype.Service;
import com.sampurna.recipebackend.dto.HealthRequest;
@Service
public class HealthService {
    //inject HealthRepository
    private final HealthRepository healthRepository;
    public HealthService(HealthRepository healthRepository) {
        this.healthRepository = healthRepository;
    }
    public void checkHealth(HealthRequest request){
        //String status = healthRepository.getServiceName(request.getServiceName());
        HealthEntity entity = healthRepository.findByServiceName
                (request.getServiceName());
        if (entity == null){
            entity = new HealthEntity();
            entity.setServiceName(request.getServiceName());
        }
        //HealthEntity myEntity = new HealthEntity();
        //myEntity.setServiceName(request.getServiceName());
        entity.setStatus(request.getStatus());
        healthRepository.save(entity);

//        if (status.equals("DOWN")){
//            throw new ServiceDownException("Service is down");
//        }
        if ("DOWN".equals(entity.getStatus())){
            throw new ServiceDownException("Service is down");
        }
    }

}
