package com.sampurna.recipebackend.service;

import com.sampurna.recipebackend.dto.HealthRequest;
import com.sampurna.recipebackend.entity.HealthEntity;
import com.sampurna.recipebackend.exception.ServiceDownException;
import com.sampurna.recipebackend.repository.HealthRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class HealthServiceTest {
    @Mock
    private HealthRepository healthRepository;

    @InjectMocks
    private HealthService healthService;


    @Test
    void shouldThrowExceptionWhenStatusIsDown() {
        HealthEntity healthEntity = new HealthEntity();
        healthEntity.setServiceName("auth-service");
        healthEntity.setStatus("DOWN");

        when(healthRepository.findByServiceName(healthEntity.getServiceName())).thenReturn(healthEntity);

        assertThrows(ServiceDownException.class, () -> {
            HealthRequest request = new HealthRequest();
            request.setServiceName(healthEntity.getServiceName());
            request.setStatus("DOWN");
            healthService.checkHealth(request);
        });
    }

    @Test
    void shouldNotThrowExceptionWhenStatusIsUp() {
        HealthEntity healthEntity = new HealthEntity();
        healthEntity.setServiceName("auth-service");
        healthEntity.setStatus("UP");

        when(healthRepository.findByServiceName(healthEntity.getServiceName())).thenReturn(healthEntity);

        assertDoesNotThrow(()-> {
            HealthRequest request = new HealthRequest();
            request.setServiceName(healthEntity.getServiceName());
            request.setStatus("UP");
            healthService.checkHealth(request);
        });
    }
}
