package com.scube.config.sql_storage.rabbit.get_by_name;

import com.scube.config.sql_storage.SqlStorageMapper;
import com.scube.config.sql_storage.SqlStorageService;
import com.scube.config.sql_storage.web.dto.SqlStorageResponse;
import com.scube.rabbit.core.RabbitResult;
import com.scube.rabbit.core.fanout.subscriber.FanoutListenerRpc;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
class GetSqlStorageByNameQueryHandler extends FanoutListenerRpc<GetSqlStorageByNameQuery, SqlStorageResponse> {
    private final SqlStorageService sqlStorageService;
    private final SqlStorageMapper mapper;

    @Override
    public RabbitResult<SqlStorageResponse> consume(GetSqlStorageByNameQuery event) {
        return RabbitResult.of(() -> sqlStorageService.getByNameOrThrow(event.name()));
    }
}