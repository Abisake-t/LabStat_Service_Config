package com.scube.config.json_storage.rabbit;

import com.fasterxml.jackson.databind.JsonNode;
import com.scube.config.json_storage.JsonStorageService;
import com.scube.rabbit.core.RabbitResult;
import com.scube.rabbit.core.fanout.subscriber.FanoutListenerRpc;
import com.scube.rabbit.core.fanout.subscriber.IRabbitFanoutSubscriberRpc;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
class GetJsonStorageQueryHandler extends FanoutListenerRpc<GetJsonStorageQuery, GetJsonStorageQueryResponse> {
    private final JsonStorageService jsonStorageService;

    @Override
    public RabbitResult<GetJsonStorageQueryResponse> consume(GetJsonStorageQuery event) {
        return RabbitResult.of(() -> {
            var result = jsonStorageService.getFirstOrThrow(null, null, event.properties());
            return new GetJsonStorageQueryResponse(result.getJsonData());
        });
    }
}

// @formatter:off
record GetJsonStorageQueryResponse(JsonNode jsonData) { }
record GetJsonStorageQuery(Map<String, Object> properties) implements IRabbitFanoutSubscriberRpc<GetJsonStorageQueryResponse> { }