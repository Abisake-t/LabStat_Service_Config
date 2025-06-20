package com.scube.config.app_property.rabbit;

import com.scube.rabbit.core.fanout.publisher.IRabbitFanoutPublisher;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AppPropertyChangedEvent implements IRabbitFanoutPublisher {
}