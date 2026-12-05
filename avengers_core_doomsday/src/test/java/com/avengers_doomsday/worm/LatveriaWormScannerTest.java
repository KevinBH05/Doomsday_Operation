package com.avengers.doomsday.worm;

import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.Assert.*;

public class LatveriaWormScannerTest {

    @Test
    public void shouldFlagKnownWormSignature() {
        LatveriaWormScanner scanner = new LatveriaWormScanner();
        assertTrue(scanner.containsMaliciousSignature("packet_DOOM_BOT_HOOK_v1"));
        assertTrue(scanner.containsMaliciousSignature("override_VON_DOOM_KERNEL_OVERRIDE_payload"));
        assertFalse(scanner.containsMaliciousSignature("clean_stark_telemetry"));
    }

    @Test
    public void shouldBuildQuarantineReportWithMatchingSignaturesOnly() {
        LatveriaWormScanner scanner = new LatveriaWormScanner();
        String report = scanner.buildQuarantineReport(
                Arrays.asList("SAFE_PING", "LATVERIA_SOCKET_LEAK", "VON_DOOM_KERNEL_OVERRIDE")
        );
        assertEquals("QUARANTINE_LOG|LATVERIA_SOCKET_LEAK;VON_DOOM_KERNEL_OVERRIDE;", report);
    }

    @Test
    public void shouldBuildEmptyQuarantineReportWhenNullOrNoMatches() {
        LatveriaWormScanner scanner = new LatveriaWormScanner();
        assertEquals("QUARANTINE_LOG|", scanner.buildQuarantineReport(Collections.singletonList("SAFE_PING")));
        assertEquals("QUARANTINE_LOG|", scanner.buildQuarantineReport(null));
    }

    @Test
    public void shouldEstimateInfectionWeight() {
        LatveriaWormScanner scanner = new LatveriaWormScanner();
        assertEquals(Long.valueOf(0L), scanner.estimateInfectionWeight(0));
        assertEquals(Long.valueOf(50L), scanner.estimateInfectionWeight(2));
    }
}