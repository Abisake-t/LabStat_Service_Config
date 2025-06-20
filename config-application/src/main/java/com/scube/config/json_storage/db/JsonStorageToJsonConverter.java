package com.scube.config.json_storage.db;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.lang.Nullable;
import org.springframework.util.ObjectUtils;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Converter
@RequiredArgsConstructor
public class JsonStorageToJsonConverter implements AttributeConverter<JsonNode, String> {
    @Autowired
    private ObjectMapper objectMapper;

    @Override
    public String convertToDatabaseColumn(@Nullable JsonNode map) {
        if (map == null) return null;

        try {
            return objectMapper.writeValueAsString(map);
        } catch (Exception e) {
            log.error("HashMapConverter.convertToDatabaseColumn() error", e);
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error while converting map to JSON", e);
        }
    }

    @Override
    public JsonNode convertToEntityAttribute(@Nullable String json) {
        if (json == null) return objectMapper.createObjectNode();

        try {
            var map = objectMapper.readValue(json, new TypeReference<JsonNode>() {
            });
            if (ObjectUtils.isEmpty(map)) return objectMapper.createObjectNode();
            return map;
        } catch (Exception e) {
            log.error("MapToJsonConverter.convertToEntityAttribute() error", e);
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error while converting map from JSON", e);
        }
    }
}