package com.avengers.doomsday.core;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class DefenseCore {

    private final List<String> activeSectors = new ArrayList<String>();

    public DefenseCore() {
        activeSectors.add("NEW_YORK");
        activeSectors.add("SOKOVIA_REMNANT");
        activeSectors.add("WAKANDA_PERIMETER");
    }

    public List<String> getActiveSectors() {
        return new ArrayList<String>(activeSectors);
    }

    public boolean isSectorProtected(String sector) {
        if (sector == null) {
            return false;
        }
        for (int i = 0; i < activeSectors.size(); i++) {
            if (activeSectors.get(i).equalsIgnoreCase(sector)) {
                return true;
            }
        }
        return false;
    }

    // Patrón legado de Java 8: SimpleDateFormat mutable y no seguro entre hilos
    public String formatAlertTimestamp(Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.format(date);
    }

    // Constructor obsoleto (deprecated desde Java 9) para que OpenRewrite detecte modernización
    public Integer calculateThreatLevel(int wormSignals) {
        return new Integer(wormSignals * 10);
    }

    // Sabotaje manual de Doom: método legacy que se renombrará con ChangeMethodName en rewrite.yml
    public String injectLatveriaPayloadLegacy(String target) {
        return "SABOTAGE_ACTIVE:" + target;
    }
}