package com.avengers.doomsday.worm;

import java.util.Arrays;
import java.util.List;

public class LatveriaWormScanner {

    private static final List<String> KNOWN_WORM_SIGNATURES = Arrays.asList(
            "DOOM_BOT_HOOK",
            "LATVERIA_SOCKET_LEAK",
            "LEGACY_DESERIAL_TRAP",
            "VON_DOOM_KERNEL_OVERRIDE"
    );

    public String buildQuarantineReport(List<String> detectedSignatures) {
        if (detectedSignatures == null || detectedSignatures.isEmpty()) {
            return "QUARANTINE_LOG|";
        }

        // Uso clásico de StringBuffer y bucle indexado propio de código antiguo
        StringBuffer report = new StringBuffer();
        report.append("QUARANTINE_LOG|");
        for (int i = 0; i < detectedSignatures.size(); i++) {
            String sig = detectedSignatures.get(i);
            if (KNOWN_WORM_SIGNATURES.contains(sig)) {
                report.append(sig).append(";");
            }
        }
        return report.toString();
    }

    public boolean containsMaliciousSignature(String payload) {
        if (payload == null || payload.isEmpty()) {
            return false;
        }
        for (String sig : KNOWN_WORM_SIGNATURES) {
            if (payload.contains(sig)) {
                return true;
            }
        }
        return false;
    }

    // Patrón obsoleto (new Long) para ejemplificar código legacy de Java 8
    public Long estimateInfectionWeight(int matchedSignatures) {
        if (matchedSignatures <= 0) {
            return new Long(0L);
        }
        return new Long(matchedSignatures * 25L);
    }
}