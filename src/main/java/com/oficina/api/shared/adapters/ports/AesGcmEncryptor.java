package com.oficina.api.shared.adapters.ports;

import com.google.errorprone.annotations.CheckReturnValue;
import com.oficina.api.shared.application.ports.Encryptor;
import java.nio.charset.StandardCharsets;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.security.crypto.encrypt.AesGcmBytesEncryptor;

@CheckReturnValue
public final class AesGcmEncryptor implements Encryptor {
    private final AesGcmBytesEncryptor encryptor;

    public AesGcmEncryptor(final byte[] key) {
        this.encryptor = AesGcmBytesEncryptor.withSecretKey(new SecretKeySpec(key, "AES")).build();
    }

    @Override
    public byte[] encrypt(final String plaintext) {
        return this.encryptor.encrypt(plaintext.getBytes(StandardCharsets.UTF_8));
    }

    @Override
    public String decrypt(final byte[] ciphertext) {
        return new String(this.encryptor.decrypt(ciphertext), StandardCharsets.UTF_8);
    }
}
