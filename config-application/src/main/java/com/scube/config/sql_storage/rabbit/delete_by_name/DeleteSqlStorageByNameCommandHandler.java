package com.scube.config.sql_storage.rabbit.delete_by_name;

import com.scube.config.sql_storage.SqlStorageService;
import com.scube.rabbit.core.fanout.subscriber.FanoutListener;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
class DeleteSqlStorageByNameCommandHandler extends FanoutListener<DeleteSqlStorageByNameCommand> {
    private final SqlStorageService sqlStorageService;

    @Override
    public void consume(DeleteSqlStorageByNameCommand event) {
        sqlStorageService.deleteByName(event.name());
    }
}