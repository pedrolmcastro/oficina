package com.oficina.api.shared.domain.entities;

import com.google.errorprone.annotations.CheckReturnValue;
import com.oficina.api.shared.domain.valueobjects.Id;

@CheckReturnValue
public abstract class Entity implements ReadOnlyEntity {
    private final Id id;

    protected Entity() {
        this(Id.Factory.DEFAULT.criar());
    }

    protected Entity(final Id id) {
        this.id = id;
    }

    @Override
    public final Id id() {
        return this.id;
    }

    @Override
    public final boolean equals(final Object object) {
        return object instanceof Entity entity && this.id.equals(entity.id);
    }

    @Override
    public final int hashCode() {
        return this.id.hashCode();
    }
}
