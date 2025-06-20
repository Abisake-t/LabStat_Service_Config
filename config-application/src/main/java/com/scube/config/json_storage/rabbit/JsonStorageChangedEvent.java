package com.scube.config.json_storage.rabbit;

import com.scube.rabbit.core.fanout.publisher.IRabbitFanoutPublisher;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class JsonStorageChangedEvent implements IRabbitFanoutPublisher {
}
