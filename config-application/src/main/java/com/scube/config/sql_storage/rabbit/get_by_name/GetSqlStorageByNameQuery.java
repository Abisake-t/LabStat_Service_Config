package com.scube.config.sql_storage.rabbit.get_by_name;

import com.scube.config.sql_storage.web.dto.SqlStorageResponse;
import com.scube.rabbit.core.fanout.subscriber.IRabbitFanoutSubscriberRpc;

public record GetSqlStorageByNameQuery(String name) implements IRabbitFanoutSubscriberRpc<SqlStorageResponse> {
}
