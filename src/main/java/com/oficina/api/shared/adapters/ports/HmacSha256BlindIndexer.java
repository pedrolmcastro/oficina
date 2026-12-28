package com.oficina.api.shared.adapters.ports;

import com.oficina.api.shared.application.ports.BlindIndexer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public final class HmacSha256BlindIndexer implements BlindIndexer {
    private static final String ALGORITHM = "HmacSHA256";

    private final SecretKeySpec key;

    public HmacSha256BlindIndexer(final byte[] key) {
        this.key = new SecretKeySpec(key, ALGORITHM);
    }

    @Override
    public byte[] apply(final String value) {
        try {
            final var mac = Mac.getInstance(ALGORITHM);
            mac.init(this.key);
            return mac.doFinal(value.getBytes(StandardCharsets.UTF_8));
        } catch (final GeneralSecurityException exception) {
            throw new IllegalStateException(exception);
        }
    }
}
