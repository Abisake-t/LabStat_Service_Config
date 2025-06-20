package com.scube.config.app_property.rabbit;

import com.scube.config.app_property.AppPropertyService;
import com.scube.rabbit.core.RabbitResult;
import com.scube.rabbit.core.fanout.subscriber.FanoutListenerRpc;
import com.scube.rabbit.core.fanout.subscriber.IRabbitFanoutSubscriberRpc;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class GetPropertiesEventHandler extends FanoutListenerRpc<GetPropertiesEventHandler.GetPropertiesEvent, GetPropertiesEventHandler.GetPropertiesEventResponse> {
    private final AppPropertyService appPropertyService;

    @Override
    public RabbitResult<GetPropertiesEventResponse> consume(GetPropertiesEvent event) {
        return RabbitResult.of(() -> new GetPropertiesEventResponse(appPropertyService.getProperties()));
    }

    public record GetPropertiesEvent() implements IRabbitFanoutSubscriberRpc<GetPropertiesEventResponse> {
    }

    public record GetPropertiesEventResponse(Map<String, String> properties) {
    }
}