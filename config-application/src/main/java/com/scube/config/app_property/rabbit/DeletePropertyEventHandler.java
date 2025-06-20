package com.scube.config.app_property.rabbit;

import com.scube.config.app_property.AppPropertyService;
import com.scube.rabbit.core.fanout.subscriber.FanoutListener;
import com.scube.rabbit.core.fanout.subscriber.IRabbitFanoutSubscriber;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DeletePropertyEventHandler extends FanoutListener<DeletePropertyEventHandler.DeletePropertyEvent> {
    private final AppPropertyService appPropertyService;

    @Override
    public void consume(DeletePropertyEvent event) {
        appPropertyService.deleteProperty(event.key());
    }

    public record DeletePropertyEvent(
            String key) implements IRabbitFanoutSubscriber {
    }
}