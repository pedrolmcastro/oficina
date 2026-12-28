package com.oficina.api.shared.domain.valueobjects;

import com.google.errorprone.annotations.CheckReturnValue;

@CheckReturnValue
public abstract class Redacted {
    @Override
    public final String toString() {
        return "*";
    }
}
