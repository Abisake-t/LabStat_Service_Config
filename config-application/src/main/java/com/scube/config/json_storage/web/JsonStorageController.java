package com.scube.config.json_storage.web;

import com.fasterxml.jackson.databind.JsonNode;
import com.scube.client.ServiceUrlConstant;
import com.scube.client.annotation.GenerateHttpExchange;
import com.scube.config.json_storage.JsonStorageService;
import com.scube.config.permission.Permissions;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.security.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/json-storage")
@Validated
@GenerateHttpExchange(ServiceUrlConstant.CONFIG_SERVICE)
@RequiredArgsConstructor
public class JsonStorageController {
    private final JsonStorageService jsonStorageService;

    @GetMapping
    @RolesAllowed(Permissions.JsonStorage.GET_JSON_STORAGE)
    @Parameter(
            name = "fields",
            description = "Fields to filter by",
            schema = @Schema(type = "object")
    )
    public ResponseEntity<JsonNode> getJsonStorage(@RequestParam(required = false) Long id,
                                                   @RequestParam(required = false) UUID uuid,
                                                   @RequestParam(required = false) Map<String, Object> fields) {
        return jsonStorageService.get(id, uuid, fields);
    }

    @GetMapping("/history")
    @RolesAllowed(Permissions.JsonStorage.GET_JSON_STORAGE_HISTORY)
    @Parameter(
            name = "fields",
            description = "Fields to filter by",
            schema = @Schema(type = "object")
    )
    public ResponseEntity<JsonStorageHistoryResponse> getJsonStorageHistory(@RequestParam(required = false) Long id,
                                                                            @RequestParam(required = false) UUID uuid,
                                                                            @RequestParam(required = false) Map<String, Object> fields) {
        return jsonStorageService.getHistory(id, uuid, fields);
    }

    @PutMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @RolesAllowed(Permissions.JsonStorage.CREATE_UPDATE_JSON_STORAGE)
    @Operation(summary = "Create or update a JSON storage")
    public void createUpdateJsonStorage(@RequestParam Map<String, Object> fields, @RequestBody JsonNode jsonStorage) {
        jsonStorageService.createUpdate(fields, jsonStorage);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @RolesAllowed(Permissions.JsonStorage.DELETE_JSON_STORAGE)
    @Parameter(
            name = "fields",
            description = "Fields to filter by",
            schema = @Schema(type = "object")
    )
    public void deleteJsonStorage(@RequestParam(required = false) Long id,
                                  @RequestParam(required = false) UUID uuid,
                                  @RequestParam(required = false) Map<String, Object> fields) {
        jsonStorageService.delete(id, uuid, fields);
    }
}