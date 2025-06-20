package com.scube.config.sql_storage.rabbit.get_by_names;

import com.scube.rabbit.core.fanout.subscriber.IRabbitFanoutSubscriberRpc;

public record GetSqlStorageByNamesQuery(
        String... names) implements IRabbitFanoutSubscriberRpc<GetSqlStorageByNamesQueryResponse> {
}
