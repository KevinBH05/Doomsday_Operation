# 🛡️ Avengers Core — Modernización Automatizada con OpenRewrite

> **Alerta de Seguridad Prioritaria:** El sistema de defensa de la Torre sigue operativo, pero funciona sobre arquitectura obsoleta de Java 8 y JUnit 4. El Dr. Doom ha detectado estas brechas y ha desplegado el malware `Latveria-Worm`. Tu misión es modernizar el núcleo a **Java 21 y JUnit 5** de forma segura y automatizada antes de que caigan los escudos.

Este repositorio sirve como base para el laboratorio práctico de **OpenRewrite**, diseñado para experimentar el flujo completo de evaluación, migración automatizada y creación de recetas declarativas a medida.

---

## 📋 Prerrequisitos

* **JDK 25** instalado y configurado en tu variable de entorno `JAVA_HOME`.
* **Git** instalado.
* **Maven Wrapper** incluido en el proyecto (`./mvnw` en Linux/macOS o `.\mvnw.cmd` en Windows PowerShell), por lo que no necesitas tener Maven instalado globalmente.

---

## 🚀 Fases de la Misión

### Fase 1: El último legado de Stark (Línea Base)
Asegura el perímetro descargando el proyecto y verificando que la línea base compila y pasa sus pruebas heredadas en JUnit 4 antes de realizar cualquier modificación.

1. **Clona el repositorio y accede al directorio:**
   ```bash
   git clone <URL_DEL_REPOSITORIO>
   cd avengers-core
   ```

2. **Ejecuta los tests iniciales:**
   ```bash
   # Windows (PowerShell)
   .\mvnw.cmd test

   # Linux / macOS
   ./mvnw test
   ```

3. **Inspecciona el banner de telemetría actual:**
   ```bash
   # Windows (PowerShell)
   .\mvnw.cmd clean package -DskipTests; java -jar target\avengers-core-1.8.0-LEGACY.jar

   # Linux / macOS
   ./mvnw clean package -DskipTests && java -jar target/avengers-core-1.8.0-LEGACY.jar
   ```

---

### Fase 2: Vigilancia en el perímetro (Análisis `dryRun`)
Un movimiento en falso podría apagar los reactores. Simula la migración sin alterar el código fuente real para auditar qué patrones obsoletos está aprovechando Doom.

1. **Revisa la configuración de OpenRewrite** en `pom.xml` y las recetas definidas en `rewrite.yml`.
2. **Lanza la simulación:**
   ```bash
   .\mvnw.cmd rewrite:dryRun
   ```
3. **Inspecciona el parche generado** en `target/rewrite/rewrite.patch` para evaluar el impacto antes de aplicar cambios.
   > ⚠️ **Nota importante:** Guarda una copia de `target/rewrite/rewrite.patch` en una ubicación segura ahora, ya que ejecutando `mvn clean` más adelante se eliminará la carpeta `target/`.

---

### Fase 3: Protocolo Vengadores: Renacimiento (Ejecución)
Con el diagnóstico validado, ejecuta la reconstrucción automática del código fuente y las dependencias hacia Java 21 y JUnit 5.

1. **Aplica las recetas de OpenRewrite:**
   ```bash
   .\mvnw.cmd rewrite:run
   ```
2. **Audita la transformación** revisando los nuevos imports, anotaciones y aserciones (`Assertions.assertEquals`):
   ```bash
   git diff
   ```
3. **Valida la integridad del sistema** pasando la batería de tests migrados y comprobando el nuevo banner de estado:
   ```bash
   .\mvnw.cmd test
   .\mvnw.cmd clean package -DskipTests; java -jar target\avengers-core-1.8.0-LEGACY.jar
   ```

---

### Fase 4: El precio del multiverso (Reglas a medida)
Las recetas estándar salvan la base, pero no conocen la lógica interna de los Vengadores. Refuerza el código añadiendo reglas personalizadas.

1. Edita el archivo `rewrite.yml` para incorporar transformaciones adicionales (por ejemplo, limpieza de código o renombrado de métodos internos mediante `org.openrewrite.java.ChangeMethodName`).
2. Repite el ciclo de trabajo (`dryRun` $\rightarrow$ `run` $\rightarrow$ `git diff`) para validar tu versión definitiva.
3. Ejecuta los tests y verifica el banner final del sistema.

---

## 📦 Entregable

Para completar la práctica, sube al **Campus Virtual** un archivo `.zip` (sin carpetas `target/` ni `.git/`) que contenga únicamente:

1. `rewrite.patch` (el archivo generado en la Fase 2).
2. `rewrite.yml` (tu archivo final modificado en la Fase 4).
3. Una captura de pantalla de la terminal mostrando **`BUILD SUCCESS`** tras ejecutar los tests migrados.
