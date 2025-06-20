package com.scube.config.sql_storage.web.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
public class SqlStorageResponse {
    private UUID uuid;
    private Long id;
    private String name;
    private String description;
    private String sql;
}