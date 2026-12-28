package com.oficina.api.shared.application.ports;

import com.google.errorprone.annotations.CheckReturnValue;
import java.util.function.Function;

@CheckReturnValue
@FunctionalInterface
public interface BlindIndexer extends Function<String, byte[]> {}
