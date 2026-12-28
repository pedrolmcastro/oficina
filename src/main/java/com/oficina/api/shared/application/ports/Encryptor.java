package com.oficina.api.shared.application.ports;

import com.google.errorprone.annotations.CheckReturnValue;

@CheckReturnValue
public interface Encryptor {
    public abstract byte[] encrypt(final String plaintext);

    public abstract String decrypt(final byte[] ciphertext);
}
