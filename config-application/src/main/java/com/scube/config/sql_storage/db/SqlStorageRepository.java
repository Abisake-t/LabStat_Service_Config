package com.scube.config.sql_storage.db;

import com.scube.audit.auditable.repositories.AuditableEntityRepository;
import jakarta.validation.constraints.Size;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SqlStorageRepository extends AuditableEntityRepository<SqlStorage, Long> {
    Optional<SqlStorage> findByName(@Size(max = 255) String name);

    List<SqlStorage> findAllByNameIn(String[] names);

    List<SqlStorage> findByNameStartingWith(@Size(max = 255) String name);
}