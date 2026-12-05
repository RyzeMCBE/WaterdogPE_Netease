package dev.waterdog.waterdogpe.utils;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ExactNameIdentityTest {
    @Test void transportIsStableAndCaseSensitive() {
        assertEquals(ExactNameIdentity.transportId("RyzeMC"), ExactNameIdentity.transportId("RyzeMC"));
        assertNotEquals(ExactNameIdentity.transportId("RyzeMC"), ExactNameIdentity.transportId("ryzemc"));
        assertNotEquals(ExactNameIdentity.transportId("RyzeMC"), ExactNameIdentity.transportId("RYZEMC"));
        assertNotEquals(ExactNameIdentity.transportId("Ryze MC"), ExactNameIdentity.transportId("Ryze_MC"));
    }
    @Test void rejectsAmbiguousAndUnsafeNamesWithoutRewriting() {
        assertFalse(ExactNameIdentity.valid("RyzeMC "));
        assertFalse(ExactNameIdentity.valid(" RyzeMC"));
        assertFalse(ExactNameIdentity.valid("CONSOLE"));
        assertFalse(ExactNameIdentity.valid("a/b"));
        assertFalse(ExactNameIdentity.valid("a\nb"));
        assertTrue(ExactNameIdentity.valid("Ryze MC"));
    }
}
