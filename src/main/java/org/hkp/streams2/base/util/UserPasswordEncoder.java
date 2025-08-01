package org.hkp.streams2.base.util;

import de.mkammerer.argon2.Argon2Advanced;
import de.mkammerer.argon2.Argon2Factory;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.crypto.keygen.BytesKeyGenerator;
import org.springframework.security.crypto.keygen.KeyGenerators;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

@Component
@NoArgsConstructor
public class UserPasswordEncoder {
    private static final int ITERATIONS = 2;
    private static final int MEMORY = 4096;
    private static final int PARALLELISM = 1;
    private static final byte[] SALT = {90, -78, 77, -28, -37, 1, 76, 84, -105, -53, -4, -69, -27, -99, 31, 100};
    public static final Argon2Factory.Argon2Types TYPE = Argon2Factory.Argon2Types.ARGON2id;
    private static final Argon2Advanced encoder = Argon2Factory.createAdvanced(TYPE, 16, 32);
    private final BytesKeyGenerator saltGenerator = KeyGenerators.secureRandom(16);
    ;

    private final String prefix = "$argon2id$v=19$m=4096,t=2,p=1";

    public String encode(String rawPassword) {
        return encoder.hash(ITERATIONS, MEMORY, PARALLELISM, rawPassword.toCharArray(), StandardCharsets.UTF_8, SALT);
    }

    public boolean matches(String rawPassword, String encodedPassword) {
        if (StringUtils.isBlank(rawPassword) || StringUtils.isBlank(encodedPassword)) return false;
        return encodedPassword.equals(encode(rawPassword));
    }

    public boolean verify(String rawPassword, String encodedPassword) {
        return encoder.verify(encodedPassword, rawPassword.toCharArray());
    }
}