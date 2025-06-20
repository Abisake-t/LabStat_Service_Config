package com.scube.config.json_storage.rabbit;

import com.scube.config.json_storage.JsonStorageService;
import com.scube.rabbit.core.fanout.subscriber.FanoutListener;
import com.scube.rabbit.core.fanout.subscriber.IRabbitFanoutSubscriber;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
class DeleteJsonStorageCommandHandler extends FanoutListener<DeleteJsonStorageCommand> {
    private final JsonStorageService jsonStorageService;

    @Override
    public void consume(DeleteJsonStorageCommand event) {
        jsonStorageService.delete(null, null, event.properties());
    }
}

record DeleteJsonStorageCommand(Map<String, Object> properties) implements IRabbitFanoutSubscriber {
}