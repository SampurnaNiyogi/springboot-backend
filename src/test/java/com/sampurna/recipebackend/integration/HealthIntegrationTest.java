package com.sampurna.recipebackend.integration;

import com.sampurna.recipebackend.dto.HealthRequest;
import com.sampurna.recipebackend.entity.HealthEntity;
import com.sampurna.recipebackend.exception.ServiceDownException;
import com.sampurna.recipebackend.repository.HealthRepository;
import com.sampurna.recipebackend.service.HealthService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class HealthIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private HealthRepository  healthRepository;
    @Autowired
    private HealthService healthService;

    @Test
    void contextLoads() {

    }

    @Test
    void shouldPersistHealthStatusUp() throws Exception{
        mockMvc.perform(post("/health").contentType(MediaType.APPLICATION_JSON).content("{\"serviceName\":\"auth-service\",\"status\":\"UP\"}")).andExpect(status().isOk());
        HealthEntity entity = healthRepository.findByServiceName("auth-service");

        assert entity != null;
        assert entity.getStatus().equals("UP");
    }

    @Test
    void shouldPersistHealthStatusDown() throws Exception{

        mockMvc.perform(post("/health").contentType(MediaType.APPLICATION_JSON).content("{\"serviceName\":\"auth-service\",\"status\":\"DOWN\"}")).andExpect(status().is(503)).andExpect(jsonPath("$.message").value("Service Down"));
        HealthEntity entity = healthRepository.findByServiceName("auth-service");
        assert entity != null;
        assert entity.getStatus().equals("DOWN");
    }

    @Test
    void shouldPersistState() throws Exception{
        mockMvc.perform(post("/health").contentType(MediaType.APPLICATION_JSON).content("{\"serviceName\":\"auth-service\",\"status\":\"UP\"}")).andExpect(status().isOk());
        mockMvc.perform(post("/health").contentType(MediaType.APPLICATION_JSON).content("{\"serviceName\":\"auth-service\",\"status\":\"DOWN\"}")).andExpect(status().is(503)).andExpect(jsonPath("$.message").value("Service Down"));

        long count = healthRepository.count();
        assert count == 1;

        HealthEntity entity = healthRepository.findByServiceName("auth-service");
        assert entity != null;
        assert entity.getStatus().equals("DOWN");
    }

}
