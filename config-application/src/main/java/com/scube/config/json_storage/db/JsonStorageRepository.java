package com.scube.config.json_storage.db;


import com.scube.audit.auditable.repositories.AuditableEntityRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JsonStorageRepository extends AuditableEntityRepository<JsonStorage, Long> {
}
