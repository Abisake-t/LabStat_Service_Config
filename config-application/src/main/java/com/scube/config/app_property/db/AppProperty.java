package com.scube.config.app_property.db;

import com.scube.audit.auditable.entity.AuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

@Entity
@Table(name = AppProperty.TABLE_NAME)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Audited
@EntityListeners(AppPropertyPublishChangedEvent.class)
public class AppProperty extends AuditableEntity {
    public static final String TABLE_NAME = "app_property";
    public static final String PROPERTY_KEY = "property_key";
    public static final String PROPERTY_VALUE = "property_value";

    @Size(max = 255)
    @Column(name = PROPERTY_KEY, unique = true, nullable = false)
    private String key;

    @Column(name = PROPERTY_VALUE, columnDefinition = "text", nullable = false)
    private String value;
}