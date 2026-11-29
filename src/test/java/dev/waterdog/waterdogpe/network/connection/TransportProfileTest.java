package dev.waterdog.waterdogpe.network.connection;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TransportProfileTest {
    @Test
    void netherNetUsesStandardBedrockWithoutRakNetChannelOptions() {
        assertFalse(TransportProfile.NETHERNET.isNetEase());
        assertFalse(TransportProfile.NETHERNET.supportsEncryption());
    }

    @Test
    void netEaseDetectionPreservesRakNetV8() {
        assertTrue(TransportProfile.raknet(8).isNetEase());
    }

    @Test
    void ordinaryRakNetUsesStandardBedrockCodec() {
        for (int version : new int[]{7, 9, 10, 11}) {
            assertFalse(TransportProfile.raknet(version).isNetEase());
        }
    }
}
