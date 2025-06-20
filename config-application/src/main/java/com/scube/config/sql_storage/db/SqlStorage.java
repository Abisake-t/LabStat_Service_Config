package com.scube.config.sql_storage.db;

import com.scube.audit.auditable.entity.AuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.envers.Audited;

@Entity
@Table(name = SqlStorage.TABLE_NAME)
@Getter
@Setter
@Audited
@NoArgsConstructor
@Accessors(chain = true)
@EntityListeners(SqlStoragePublishChangedEventEntityListener.class)
public class SqlStorage extends AuditableEntity {
    public static final String TABLE_NAME = "sql_storage";

    @Size(max = 255)
    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @Size(max = 500)
    private String description;

    @Column(name = "sql_query", columnDefinition = "text", nullable = false)
    private String sql;
}