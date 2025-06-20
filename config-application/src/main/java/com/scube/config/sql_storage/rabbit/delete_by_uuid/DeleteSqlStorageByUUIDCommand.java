package com.scube.config.sql_storage.rabbit.delete_by_uuid;

import com.scube.rabbit.core.fanout.subscriber.IRabbitFanoutSubscriber;

import java.util.UUID;

public record DeleteSqlStorageByUUIDCommand(UUID uuid) implements IRabbitFanoutSubscriber {
}
