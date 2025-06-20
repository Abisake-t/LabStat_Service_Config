package com.scube.config.sql_storage.web;

import com.scube.client.ServiceUrlConstant;
import com.scube.client.annotation.GenerateHttpExchange;
import com.scube.config.permission.Permissions;
import com.scube.config.sql_storage.SqlStorageService;
import com.scube.config.sql_storage.web.dto.SqlStorageRequest;
import com.scube.config.sql_storage.web.dto.SqlStorageResponse;
import com.scube.lib.misc.annotations.validation.NoValidation;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/sql-storage")
@Validated
@GenerateHttpExchange(ServiceUrlConstant.CONFIG_SERVICE)
@RequiredArgsConstructor
public class SqlStorageController {
    private final SqlStorageService sqlStorageService;

    @GetMapping("/all")
    @RolesAllowed(Permissions.SqlStorage.GET_ALL)
    public Page<SqlStorageResponse> getAll(@PageableDefault(sort = "name") Pageable pageable) {
        return sqlStorageService.getAll(pageable);
    }

    @GetMapping("/id/{id}")
    @RolesAllowed(Permissions.SqlStorage.GET)
    public SqlStorageResponse get(@PathVariable Long id) {
        return sqlStorageService.getByIdOrThrow(id);
    }

    @GetMapping("/uuid/{uuid}")
    @RolesAllowed(Permissions.SqlStorage.GET_BY_UUID)
    public SqlStorageResponse getByUuid(@PathVariable UUID uuid) {
        return sqlStorageService.getByUuidOrThrow(uuid);
    }

    @GetMapping("/name/{name}")
    @RolesAllowed(Permissions.SqlStorage.GET_BY_NAME)
    public SqlStorageResponse getByName(@PathVariable @Size(max = 255) String name) {
        return sqlStorageService.getByNameOrThrow(name);
    }

    @GetMapping("/names")
    @RolesAllowed(Permissions.SqlStorage.GET_NAMES)
    public Collection<SqlStorageResponse> getNames(@RequestParam @NoValidation String... names) {
        return sqlStorageService.getAllByNames(names);
    }

    @GetMapping("/name-starts-with/{prefix}")
    @RolesAllowed(Permissions.SqlStorage.GET_ALL)
    public Collection<SqlStorageResponse> getAll(@PathVariable @NotEmpty String prefix) {
        return sqlStorageService.getAllByNameStartsWith(prefix);
    }

    @PutMapping("/name/{name}")
    @ResponseStatus(HttpStatus.OK)
    @RolesAllowed(Permissions.SqlStorage.CREATE_OR_UPDATE)
    public SqlStorageResponse createOrUpdate(@PathVariable @Size(max = 255) String name, @RequestBody @NoValidation String sql) {
        return sqlStorageService.createOrUpdate(new SqlStorageRequest(name, sql));
    }

    @PostMapping("import")
    @ResponseStatus(HttpStatus.OK)
    @RolesAllowed(Permissions.SqlStorage.CREATE_OR_UPDATE_2)
    public List<SqlStorageResponse> createOrUpdate(@RequestBody @Valid List<SqlStorageRequest> requests) {
        return sqlStorageService.createOrUpdate(requests);
    }

    @PutMapping
    @ResponseStatus(HttpStatus.OK)
    @RolesAllowed(Permissions.SqlStorage.CREATE_OR_UPDATE_1)
    public SqlStorageResponse createOrUpdate(@RequestBody @Valid SqlStorageRequest request) {
        return sqlStorageService.createOrUpdate(request);
    }

    @DeleteMapping("/id/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @RolesAllowed(Permissions.SqlStorage.DELETE_BY_ID)
    public void deleteById(@PathVariable Long id) {
        sqlStorageService.deleteById(id);
    }

    @DeleteMapping("/uuid/{uuid}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @RolesAllowed(Permissions.SqlStorage.DELETE_BY_UUID)
    public void deleteByUuid(@PathVariable UUID uuid) {
        sqlStorageService.deleteByUuid(uuid);
    }

    @DeleteMapping("/name/{name}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @RolesAllowed(Permissions.SqlStorage.DELETE_BY_NAME)
    public void deleteByName(@PathVariable @Size(max = 255) String name) {
        sqlStorageService.deleteByName(name);
    }
}