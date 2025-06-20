package com.scube.config.sql_storage.rabbit.get_by_uuid;

import com.scube.config.sql_storage.web.dto.SqlStorageResponse;
import com.scube.rabbit.core.fanout.subscriber.IRabbitFanoutSubscriberRpc;

import java.util.UUID;

public record GetSqlStorageByUUIDQuery(
        UUID uuid) implements IRabbitFanoutSubscriberRpc<SqlStorageResponse> {
}