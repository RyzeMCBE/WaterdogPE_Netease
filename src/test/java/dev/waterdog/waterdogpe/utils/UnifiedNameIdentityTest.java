package dev.waterdog.waterdogpe.utils;

import org.junit.jupiter.api.Test;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

class UnifiedNameIdentityTest {
    @Test
    void matchesNukkitOfflineAlgorithm() {
        UUID expected = UUID.nameUUIDFromBytes("OfflinePlayer:steve".getBytes(StandardCharsets.UTF_8));
        assertEquals(expected, UnifiedNameIdentity.uuid("Steve"));
        assertEquals(expected, UnifiedNameIdentity.uuid("STEVE"));
        assertNotEquals(expected, UnifiedNameIdentity.uuid("Alex"));
        assertThrows(IllegalStateException.class, () -> UnifiedNameIdentity.uuid(" "));
    }
}
