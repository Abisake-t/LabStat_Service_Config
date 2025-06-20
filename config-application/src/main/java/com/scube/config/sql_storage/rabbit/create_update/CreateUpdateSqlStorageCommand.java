package com.scube.config.sql_storage.rabbit.create_update;

import com.scube.rabbit.core.fanout.subscriber.IRabbitFanoutSubscriber;

public record CreateUpdateSqlStorageCommand(String name, String description,
                                            String sql) implements IRabbitFanoutSubscriber {
}