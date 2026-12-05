package com.avengers.doomsday.core;

import java.io.DataInputStream;
import java.io.InputStream;

public class DoomsdayRuntimeBanner {

    public static String buildBanner(int classBytecodeMajor, String runtimeVersion) {
        boolean isLegacyBytecode = classBytecodeMajor > 0 && classBytecodeMajor <= 52;
        boolean isLegacyRuntime = runtimeVersion != null && runtimeVersion.startsWith("1.8");

        if (isLegacyBytecode || isLegacyRuntime) {
            return String.join("\n",
                    "==========================================================================",
                    "  [ALERTA DE SISTEMA - NUCLEO LEGADO JAVA 8 | Runtime: " + runtimeVersion + "]",
                    "  \"Arquitectura Mark IV de Stark Industries detectada.",
                    "   Esta tecnologia obsoleta no resistira el asalto de Victor von Doom.\"",
                    "  Estado: VULNERABLE. Se requiere modernizacion urgente del nucleo.",
                    "=========================================================================="
            );
        }

        int targetJava = classBytecodeMajor >= 44 ? (classBytecodeMajor - 44) : 21;
        return String.join("\n",
                "==========================================================================",
                "  [SISTEMA ONLINE - NUCLEO MODERNIZADO JAVA " + targetJava + " | Runtime: " + runtimeVersion + "]",
                "  \"Protocolo Stark-Wakanda actualizado y blindado contra Latveria.",
                "   Los Vengadores estan listos para el dia del juicio (Doomsday).\"",
                "  Estado: OPERATIVO. Preparados para la proxima gran amenaza.",
                "=========================================================================="
        );
    }

    static int readOwnClassMajorVersion() {
        String resourceName = DoomsdayRuntimeBanner.class.getSimpleName() + ".class";
        try (InputStream is = DoomsdayRuntimeBanner.class.getResourceAsStream(resourceName);
             DataInputStream dis = new DataInputStream(is)) {
            if (dis.readInt() != 0xCAFEBABE) {
                return -1;
            }
            dis.readUnsignedShort(); // minor version
            return dis.readUnsignedShort(); // major version (52 = Java 8, 65 = Java 21)
        } catch (Exception e) {
            return -1;
        }
    }

    public static void main(String[] args) {
        int bytecodeMajor = readOwnClassMajorVersion();
        String runtimeVersion = System.getProperty("java.version");
        System.out.println(buildBanner(bytecodeMajor, runtimeVersion));
    }
}