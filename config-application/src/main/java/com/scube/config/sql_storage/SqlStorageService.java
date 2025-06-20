package com.scube.config.sql_storage;

import com.scube.audit.auditable.services.AuditableEntityService;
import com.scube.config.sql_storage.db.SqlStorage;
import com.scube.config.sql_storage.db.SqlStorageRepository;
import com.scube.config.sql_storage.web.dto.SqlStorageRequest;
import com.scube.config.sql_storage.web.dto.SqlStorageResponse;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@Validated
@RequiredArgsConstructor
@Transactional
public class SqlStorageService extends AuditableEntityService<Long, SqlStorage, SqlStorageRepository> {
    private final SqlStorageMapper mapper;

    public Page<SqlStorageResponse> getAll(Pageable pageable) {
        log.debug("Getting all sql storages");
        Page<SqlStorage> result = repository.findAll(pageable);
        return result.map(mapper::toDto);
    }

    public Collection<SqlStorageResponse> getAllByNameStartsWith(String prefix) {
        Collection<SqlStorage> result = repository.findByNameStartingWith(prefix);
        return mapper.toDto(result);
    }

    public SqlStorageResponse getByIdOrThrow(Long id) {
        log.debug("Getting sql storage by id: {}", id);
        SqlStorage entity = findByIdOrThrow(id);
        return mapper.toDto(entity);
    }

    public SqlStorageResponse getByUuidOrThrow(UUID uuid) {
        log.debug("Getting sql storage by uuid: {}", uuid);
        var entity = findByUuidOrThrow(uuid);
        return mapper.toDto(entity);
    }

    public SqlStorageResponse getByNameOrThrow(String name) {
        log.debug("Getting sql storage by name: {}", name);
        Optional<SqlStorage> entity = repository.findByName(name);
        if (entity.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Json storage with name: " + name + " not found");
        }
        return mapper.toDto(entity.get());
    }

    public Collection<SqlStorageResponse> getAllByNames(@NonNull String... names) {
        log.debug("Getting all sql storages by names: {}", names);
        var entities = repository.findAllByNameIn(names);
        return mapper.toDto(entities);
    }

    public SqlStorageResponse createOrUpdate(SqlStorageRequest request) {
        log.debug("Creating sql storage with name: {}", request.getName());
        SqlStorage entity = repository.findByName(request.getName())
                .orElse(new SqlStorage());
        mapper.updateEntity(entity, request);
        entity = repository.save(entity);
        return mapper.toDto(entity);
    }

    @Transactional
    public List<SqlStorageResponse> createOrUpdate(List<SqlStorageRequest> requests) {
        log.debug("Importing sql storages");
        return requests.stream().map(request -> createOrUpdate(request)).toList();
    }

    public void deleteByName(String name) {
        log.debug("Deleting sql storage by name: {}", name);
        Optional<SqlStorage> entity = repository.findByName(name);
        entity.ifPresent(sqlStorage -> repository.delete(sqlStorage));
    }
}