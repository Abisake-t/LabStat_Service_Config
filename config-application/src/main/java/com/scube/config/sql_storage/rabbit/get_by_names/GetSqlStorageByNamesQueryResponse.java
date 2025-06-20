package com.scube.config.sql_storage.rabbit.get_by_names;


import com.scube.config.sql_storage.web.dto.SqlStorageResponse;

import java.util.Collection;

public record GetSqlStorageByNamesQueryResponse(Collection<SqlStorageResponse> content) {
}