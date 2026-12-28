package com.oficina.api.shared.domain.entities;

import com.google.errorprone.annotations.CheckReturnValue;
import com.oficina.api.shared.domain.valueobjects.Id;

@CheckReturnValue
public interface ReadOnlyEntity {
    public abstract Id id();
}
