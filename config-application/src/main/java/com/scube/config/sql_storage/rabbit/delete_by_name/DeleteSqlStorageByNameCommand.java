package com.scube.config.sql_storage.rabbit.delete_by_name;

import com.scube.rabbit.core.fanout.subscriber.IRabbitFanoutSubscriber;

public record DeleteSqlStorageByNameCommand(String name) implements IRabbitFanoutSubscriber {
}
