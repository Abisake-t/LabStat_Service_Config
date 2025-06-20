package com.scube.config.sql_storage.rabbit;

import com.scube.rabbit.core.fanout.publisher.IRabbitFanoutPublisher;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SqlStorageChangedEvent implements IRabbitFanoutPublisher {
}
