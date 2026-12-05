package dev.waterdog.waterdogpe.utils;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

/** Restart-only opt-in; exact names are account keys, UUIDs remain protocol adapters. */
public final class ExactNameIdentity {
    private static final boolean ENABLED = Boolean.getBoolean("ryze.exact-name-identity");
    private ExactNameIdentity() {}
    public static boolean enabled() { return ENABLED; }

    public static boolean valid(String name) {
        if (name == null || name.isBlank() || !name.equals(name.strip())
                || name.equalsIgnoreCase("console") || name.equalsIgnoreCase("rcon")
                || !StandardCharsets.UTF_8.newEncoder().canEncode(name)
                || name.getBytes(StandardCharsets.UTF_8).length > 100) return false;
        return name.codePoints().noneMatch(cp -> Character.isISOControl(cp)
                || Character.getType(cp) == Character.FORMAT || cp == 167
                || cp == '.' || cp == '/' || cp == 92 || cp == ':' || cp == '#');
    }

    public static UUID transportId(String name) {
        if (!valid(name)) throw new IllegalArgumentException("Invalid exact account name");
        return UUID.nameUUIDFromBytes(("RyzeExactName:v1:" + name).getBytes(StandardCharsets.UTF_8));
    }
}
