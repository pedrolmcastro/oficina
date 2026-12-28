package com.oficina.api.shared.adapters.ports;

import com.google.common.hash.HashFunction;
import com.google.common.hash.Hashing;
import com.google.errorprone.annotations.CheckReturnValue;
import com.oficina.api.shared.application.ports.BlindIndexer;
import java.nio.charset.StandardCharsets;

@CheckReturnValue
public final class HmacSha256BlindIndexer implements BlindIndexer {
    private final HashFunction hashFunction;

    public HmacSha256BlindIndexer(final byte[] key) {
        this.hashFunction = Hashing.hmacSha256(key);
    }

    @Override
    public byte[] apply(final String input) {
        return this.hashFunction.hashString(input, StandardCharsets.UTF_8).asBytes();
    }
}
