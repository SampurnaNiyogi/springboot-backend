package com.sampurna.recipebackend.controller;

import com.sampurna.recipebackend.dto.HealthRequest;
import com.sampurna.recipebackend.error.GlobalExceptionHandler;
import com.sampurna.recipebackend.exception.ServiceDownException;
import com.sampurna.recipebackend.service.HealthService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
public class HealthControllerTest {
    @Mock
    HealthService healthService;
    HealthController healthController;

    private MockMvc mockMvc;
    @BeforeEach
    public void setup() {
        healthController = new HealthController(healthService);
        mockMvc = MockMvcBuilders.standaloneSetup(healthController).setControllerAdvice(new GlobalExceptionHandler()).build();
    }

    @Test
    void shouldReturnHealthStatusUp() throws Exception {
        mockMvc.perform(get("/health")).andExpect(status().isOk()).andExpect(jsonPath("$.status").value("UP"));
    }

    @Test
    void shouldAcceptValidHealthRequest() throws Exception {
        mockMvc.perform(post("/health").contentType(MediaType.APPLICATION_JSON).content("{\"serviceName\":\"auth-service\",\"status\":\"UP\"}")).andExpect(status().isOk());
        verify(healthService).checkHealth(any(HealthRequest.class));
    }

    @Test
    void shouldRejectInvalidHealthRequest() throws Exception {
        mockMvc.perform(post("/health").contentType(MediaType.APPLICATION_JSON).content("{\"serviceName\":\"auth-service\"}")).andExpect(status().isBadRequest());
        verify(healthService, never()).checkHealth(any(HealthRequest.class));
    }

    @Test
    void shouldReturnServiceException() throws Exception {
        doThrow(new ServiceDownException("Service is down")).when(healthService).checkHealth(any(HealthRequest.class));
        mockMvc.perform(post("/health").contentType(MediaType.APPLICATION_JSON).content("{\"serviceName\":\"auth-service\",\"status\":\"DOWN\"}")).andExpect(status().is(503));
        verify(healthService).checkHealth(any(HealthRequest.class));
    }
}
