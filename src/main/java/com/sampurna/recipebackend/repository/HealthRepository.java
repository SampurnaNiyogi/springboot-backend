package com.sampurna.recipebackend.repository;

import com.sampurna.recipebackend.entity.HealthEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HealthRepository extends JpaRepository<HealthEntity, Long> {
    HealthEntity findByServiceName(String serviceName);
}

