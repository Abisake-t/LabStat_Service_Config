package com.scube.config.json_storage.db;

import com.scube.config.json_storage.rabbit.JsonStorageChangedEvent;
import com.scube.rabbit.core.AmqpGateway;
import jakarta.persistence.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class JsonStoragePublishChangedEvent {
    private final AmqpGateway amqpGateway;

    @PrePersist
    @PostPersist
    @PreUpdate
    @PostUpdate
    @PreRemove
    @PostRemove
    public void publish(JsonStorage sqlStorage) {
        log.info("Publishing changed event for json storage");
        amqpGateway.publish(new JsonStorageChangedEvent());
    }
}