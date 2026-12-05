package dev.waterdog.waterdogpe.utils;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.UUID;

/** Persistent account key, never a credential. Input must be the final backend-visible name. */
public final class UnifiedNameIdentity {
    private UnifiedNameIdentity() {}

    public static UUID uuid(String normalizedName) {
        if (normalizedName == null || normalizedName.isBlank()) {
            throw new IllegalStateException("Missing account name");
        }
        return UUID.nameUUIDFromBytes(("OfflinePlayer:" + normalizedName.toLowerCase(Locale.ROOT))
                .getBytes(StandardCharsets.UTF_8));
    }
}
