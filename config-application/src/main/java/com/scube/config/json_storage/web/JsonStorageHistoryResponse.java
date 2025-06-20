package com.scube.config.json_storage.web;

import com.fasterxml.jackson.databind.JsonNode;

import java.util.List;

public record JsonStorageHistoryResponse(List<JsonStorageHistory> items) {
    public record JsonStorageHistory(Number revision, JsonNode json) {
    }
}
