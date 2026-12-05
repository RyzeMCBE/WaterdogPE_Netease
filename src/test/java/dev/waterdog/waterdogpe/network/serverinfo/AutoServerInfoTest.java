package dev.waterdog.waterdogpe.network.serverinfo;

import dev.waterdog.waterdogpe.network.protocol.ProtocolVersion;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AutoServerInfoTest {
    @Test
    void legacyClientsMustUseRakNet() {
        assertFalse(AutoServerInfo.canUseNetherNet(ProtocolVersion.MINECRAFT_PE_1_16_220, false));
        assertFalse(AutoServerInfo.canUseNetherNet(ProtocolVersion.MINECRAFT_PE_1_20_50, false));
        for (ProtocolVersion version : ProtocolVersion.values()) {
            if (version.isBefore(ProtocolVersion.MINECRAFT_PE_1_20_60)) {
                assertFalse(AutoServerInfo.canUseNetherNet(version, false), version.name());
            }
        }
    }

    @Test
    void modernStandardClientsCanUseNetherNet() {
        assertTrue(AutoServerInfo.canUseNetherNet(ProtocolVersion.MINECRAFT_PE_1_20_60, false));
        assertTrue(AutoServerInfo.canUseNetherNet(ProtocolVersion.MINECRAFT_PE_1_26_45, false));
        assertTrue(AutoServerInfo.canUseNetherNet(ProtocolVersion.MINECRAFT_PE_1_26_50, false));
    }

    @Test
    void netEaseClientsNeverUseNetherNet() {
        for (ProtocolVersion version : ProtocolVersion.values()) {
            assertFalse(AutoServerInfo.canUseNetherNet(version, true), version.name());
        }
    }
}
