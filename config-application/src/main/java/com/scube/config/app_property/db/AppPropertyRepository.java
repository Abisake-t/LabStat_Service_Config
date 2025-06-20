package com.scube.config.app_property.db;

import com.scube.audit.auditable.repositories.AuditableEntityRepository;
import jakarta.validation.constraints.Size;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AppPropertyRepository extends AuditableEntityRepository<AppProperty, Long> {
    Optional<AppProperty> findByKey(@Size(max = 255) String key);
}