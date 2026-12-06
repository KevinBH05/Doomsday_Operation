package com.avengers_doomsday.core;

import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;

import java.util.Date;

import static org.junit.Assert.*;

public class DefenseCoreTest {

    private DefenseCore core;

    @Before
    public void setUp() {
        core = new DefenseCore();
    }

    @Test
    public void shouldDetectProtectedSector() {
        assertTrue(core.isSectorProtected("wakanda_perimeter"));
        assertFalse(core.isSectorProtected("LATVERIA"));
    }

    @Test
    public void shouldFormatTimestamp() {
        String formatted = core.formatAlertTimestamp(new Date(0L));
        assertNotNull(formatted);
        assertEquals(19, formatted.length());
    }

    @Test
    @Ignore("Pendiente de neutralizar sabotaje de Doom")
    public void shouldNeutralizeDoomSabotage() {
        assertEquals("SABOTAGE_ACTIVE:SHIELD", core.injectLatveriaPayloadLegacy("SHIELD"));
    }
}