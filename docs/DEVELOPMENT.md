# Entorno de desarrollo

> **Estado:** el proyecto Android está generado (`0.1.0-alpha`) pero **no se ha compilado todavía**. Este documento describe la preparación del entorno en el contenedor Toolbox `etharyx-lsm-dev` y los comandos exactos para ejecutarla. Cada paso verifica su resultado con checksums oficiales.

## 1. Principio general

- La compilación ocurre dentro del contenedor Toolbox `etharyx-lsm-dev` sobre Fedora 45 Silverblue.
- **No** se usa Flatpak para herramientas de desarrollo. OpenCode corre en Flatpak, pero no compila el proyecto.
- **No** se modifica el sistema anfitrión. Todo se instala en `$HOME`, que Toolbox comparte con el host.
- Las herramientas van en `$HOME/.local/share/etharyx-lsm/`, con una sola variable de entorno de referencia.

## 2. Estado del laboratorio

Resultados confirmados por el fundador en el entorno real:

| Herramienta | Estado | Observación |
|---|---|---|
| Fedora 45 Silverblue | Confirmado | Anfitrión |
| Toolbox `etharyx-lsm-dev` | Confirmado | Contenedor de desarrollo |
| Git | 2.56.1 | Disponible |
| ADB | 37.0.0p1 | Disponible |
| GitHub CLI (`gh`) | 2.104.0 | Disponible. No se necesita para compilar |
| OpenJDK 21 por DNF | **No disponible** | Se usa Eclipse Temurin 21 |
| Gradle, Android SDK | No instalados | Se instalan en las secciones 5 y 6 |

## 3. Versiones del proyecto

Las versiones están centralizadas en `gradle/libs.versions.toml` y `gradle/wrapper/gradle-wrapper.properties`.

| Componente | Versión | Fuente de verificación |
|---|---|---|
| JDK | Eclipse Temurin 21.0.13+2 | API oficial de Adoptium (SHA-256 publicado) |
| Gradle | 9.6.0 | `services.gradle.org` (SHA-256 publicado) |
| Android Gradle Plugin | 9.5.3 | Matriz de compatibilidad de AGP 9.5 |
| Kotlin (KGP y plugin de Compose) | 2.2.10 | Kotlin integrado de AGP 9.0–9.5 |
| Compose BOM | 2026.12.00 | Mapeo de BOM de Compose |
| ktlint (plugin Gradle) | 15.0.1 | Soporta Kotlin integrado desde 14.1.0 |
| SDK Platform | Android 36 | `compileSdk` y `targetSdk` |
| SDK Build Tools | 36.0.0 | Requisito mínimo de AGP 9.5 |
| command-line tools | build 17093898 | Repositorio oficial del SDK (SHA-1) |

Requisitos de AGP 9.5: JDK 17 como mínimo (usamos 21) y Gradle 9.6.0 como mínimo.

## 4. Preparar la variable de entorno

Crear el archivo de entorno una sola vez dentro de Toolbox:

```bash
mkdir -p "$HOME/.config/etharyx-lsm"
cat > "$HOME/.config/etharyx-lsm/env.sh" <<'EOF'
export ETHARYX_TOOLS="$HOME/.local/share/etharyx-lsm"
export JAVA_HOME="$ETHARYX_TOOLS/jdk21"
export ANDROID_HOME="$ETHARYX_TOOLS/android-sdk"
export PATH="$JAVA_HOME/bin:$ANDROID_HOME/cmdline-tools/latest/bin:$ANDROID_HOME/platform-tools:$PATH"
EOF
echo 'source "$HOME/.config/etharyx-lsm/env.sh"' >> "$HOME/.bashrc"
source "$HOME/.config/etharyx-lsm/env.sh"
```

Gradle no se añade al `PATH`. Se usa solo una vez, para generar el wrapper, con la ruta completa.

Verificar la ruta del repositorio dentro de Toolbox: `echo "$HOME/ETHARYX/ETHARYX_LSM"` debe mostrar la carpeta donde está el proyecto.

## 5. JDK 21 (Eclipse Temurin)

Requiere autorización del fundador (D4).

```bash
mkdir -p "$HOME/.cache/etharyx-lsm" && cd "$HOME/.cache/etharyx-lsm"

curl -fLO "https://github.com/adoptium/temurin21-binaries/releases/download/jdk-21.0.13.1%2B2/OpenJDK21U-jdk_x64_linux_hotspot_21.0.13.1_2.tar.gz"
echo "bb8a93f9ae6e7a693b2b721e85dbeff26ae1a77447985a8d7afcdd9c7cf6222e  OpenJDK21U-jdk_x64_linux_hotspot_21.0.13.1_2.tar.gz" | sha256sum -c -

mkdir -p "$HOME/.local/share/etharyx-lsm"
tar -xzf OpenJDK21U-jdk_x64_linux_hotspot_21.0.13.1_2.tar.gz -C "$HOME/.local/share/etharyx-lsm"
ls "$HOME/.local/share/etharyx-lsm"
```

El `ls` muestra el nombre del directorio extraído, normalmente `jdk-21.0.13.1+2`. Renombrarlo a `jdk21`:

```bash
mv "$HOME/.local/share/etharyx-lsm/jdk-21.0.13.1+2" "$HOME/.local/share/etharyx-lsm/jdk21"
```

Verificar:

```bash
"$JAVA_HOME/bin/java" -version     # debe mostrar: openjdk version "21.0.13"
```

Si `sha256sum -c` muestra `FAILED`, detener la instalación y no continuar.

## 6. Gradle 9.6.0 (opción B, distribución oficial)

Requiere autorización del fundador (D15). Solo se usa para generar el wrapper.

```bash
cd "$HOME/.cache/etharyx-lsm"

curl -fLO https://services.gradle.org/distributions/gradle-9.6.0-bin.zip
echo "bbaeb2fef8710818cf0e261201dab964c572f92b942812df0c3620d62a529a01  gradle-9.6.0-bin.zip" | sha256sum -c -

unzip -q gradle-9.6.0-bin.zip -d "$HOME/.local/share/etharyx-lsm"
"$HOME/.local/share/etharyx-lsm/gradle-9.6.0/bin/gradle" --version
```

`gradle --version` debe mostrar `Gradle 9.6.0` y `JVM: 21.0.13`.

## 7. Android SDK y Android CLI

Requiere autorización del fundador (D16). Las command-line tools no están en los repositorios de Fedora.

### 7.1 Herramienta usada: Android CLI

**Estado en el laboratorio:** Android CLI `1.1.17123800`, instalada y operativa.

**`sdkmanager` está deprecado.** Al ejecutarlo, muestra la advertencia oficial: *"The SDK Manager CLI tool (sdkmanager) is deprecated. Use Android CLI instead."* Google indica que el reemplazo es `android sdk`. Este documento usa `android sdk`. `sdkmanager` solo se menciona como referencia para scripts antiguos.

Comandos de gestión de paquetes con Android CLI:

```bash
android sdk list                                                         # paquetes instalados y disponibles
android sdk install platform-tools platforms/android-36 build-tools/36.0.0
android sdk update                                                       # actualizar paquetes instalados
android sdk remove <paquete>                                             # eliminar un paquete
```

Android CLI acepta rutas tipo `platforms/android-36` y también el estilo con punto y coma (`platforms;android-36`), por compatibilidad. Usar el estilo con barra.

Ubicación del SDK: `$ANDROID_HOME`. Si el SDK está en otra ruta, pasarla con `--sdk=/ruta` o configurarla en `~/.androidrc`.

Según la documentación de Google, `sdkmanager --licenses` ya no es necesario. Si `android sdk install` solicita licencias, leerlas y aceptarlas en la terminal.

Verificar la herramienta:

```bash
android --help
android sdk list
```

### 7.2 Command-line tools (instalación inicial)

El ejecutable `android` está en `cmdline-tools`. Descargar y verificar el paquete:

```bash
cd "$HOME/.cache/etharyx-lsm"

curl -fLO https://dl.google.com/android/repository/commandlinetools-linux-17093898_latest.zip
echo "004febf4fc1c08a429c3a8bb9811ce5b48c69652  commandlinetools-linux-17093898_latest.zip" | sha1sum -c -

mkdir -p "$ANDROID_HOME/cmdline-tools"
unzip -q commandlinetools-linux-17093898_latest.zip -d "$ANDROID_HOME/cmdline-tools"
mv "$ANDROID_HOME/cmdline-tools/cmdline-tools" "$ANDROID_HOME/cmdline-tools/latest"
```

El SHA-1 viene del archivo de repositorio oficial del SDK (`repository2-3.xml`). Google no publica en esa fuente un SHA-256 para este paquete.

Si ya existe `cmdline-tools/latest`, borrarlo antes de repetir el `mv`. Las rutas de `env.sh` apuntan a `cmdline-tools/latest/bin`.

### 7.3 Paquetes del proyecto

```bash
android sdk install platform-tools platforms/android-36 build-tools/36.0.0
android sdk list
```

## 8. Gradle Wrapper (una sola vez)

El repositorio contiene `gradle-wrapper.properties`, pero no `gradlew` ni `gradle/wrapper/gradle-wrapper.jar`. El wrapper se genera localmente con Gradle 9.6.0:

```bash
cd "$HOME/ETHARYX/ETHARYX_LSM"

"$HOME/.local/share/etharyx-lsm/gradle-9.6.0/bin/gradle" :wrapper \
  --gradle-version 9.6.0 \
  --gradle-distribution-sha256-sum bbaeb2fef8710818cf0e261201dab964c572f92b942812df0c3620d62a529a01

sha256sum gradle/wrapper/gradle-wrapper.jar
```

El checksum del `gradle-wrapper.jar` debe ser `497c8c2a7e5031f6aa847f88104aa80a93532ec32ee17bdb8d1d2f67a194a9c7`, que es el publicado por Gradle para la 9.6.0 en `services.gradle.org/distributions/gradle-9.6.0-wrapper.jar.sha256`. Si no coincide, detener y no commitear el archivo.

Después:

```bash
chmod +x gradlew
./gradlew --version
```

`gradle-wrapper.properties` debe conservar `distributionSha256Sum=bbaeb2fe...`. Revisar con `git diff gradle/wrapper/gradle-wrapper.properties`.

## 9. Compilación y pruebas

Todos los comandos se ejecutan desde la raíz del repositorio dentro de Toolbox. Cada comando describe qué verifica.

```bash
cd "$HOME/ETHARYX/ETHARYX_LSM"

./gradlew --version                 # Gradle, JVM y sistema
./gradlew :app:tasks --all | grep -i ktlint   # Confirma que existen tareas de ktlint
./gradlew :app:ktlintCheck          # Análisis estático
./gradlew :app:testDebugUnitTest    # Pruebas unitarias en JVM
./gradlew :app:assembleDebug        # APK de depuración
```

Para corregir formato automáticamente: `./gradlew :app:ktlintFormat`. Revisar los cambios antes de commitear.

El APK queda en `app/build/outputs/apk/debug/app-debug.apk`.

Una compilación se considera **exitosa** solo cuando `assembleDebug` termina con `BUILD SUCCESSFUL` y el APK existe. Esa evidencia debe registrarse en `docs/ROADMAP.md` antes de declararla.

## 10. Verificar que el wrapper JAR es versionable

El `.gitignore` incluye la negación `!gradle/wrapper/gradle-wrapper.jar`. Para comprobarlo después de generar el wrapper:

```bash
git check-ignore -v gradle/wrapper/gradle-wrapper.jar gradlew
git status --short gradle/wrapper/gradle-wrapper.jar gradlew
```

El primer comando puede mostrar la línea `.gitignore:...:!gradle/wrapper/gradle-wrapper.jar`. Eso significa que la regla lo **permite**. Lo esperado es que `git status` muestre `??` para ambos archivos.

## 11. Dispositivo físico

1. Activar **Opciones de desarrollador** y **Depuración por USB** en el teléfono.
2. Conectar el teléfono y aceptar la huella de depuración.
3. Verificar: `adb devices` debe mostrar el teléfono con estado `device`.
4. Instalar: `./gradlew :app:installDebug`.

Si el teléfono aparece como `unauthorized` o no aparece, revisar la autorización en el teléfono. Si aun así no aparece, el problema suele estar en las reglas `udev` del host. Esa corrección modifica el anfitrión y requiere autorización (D14).

## 12. Emulador (apoyo)

No se configura en esta fase. Requiere KVM (`/dev/kvm`) y pertenecer al grupo `kvm`. Verificar con `id` si el fundador lo solicita.

## 13. Android Studio

**Decisión pendiente (D13).** No hay vía aprobada de instalación. Todo el flujo anterior funciona por línea de comandos. Si se instala Android Studio más adelante, reutilizará `ANDROID_HOME` si se configura en sus preferencias.

## 14. Archivos locales y secretos

- `ANDROID_HOME` basta para que Gradle encuentre el SDK. No hace falta `local.properties`.
- Si se crea `local.properties`, contiene rutas locales. Está ignorado por Git y **no** debe subirse.
- No añadir claves de firma, `google-services.json` ni credenciales al repositorio.

## 15. Solución de problemas

| Síntoma | Causa probable | Acción |
|---|---|---|
| `sha256sum -c` dice `FAILED` | Descarga corrupta o incompleta | Borrar el archivo y repetir. No continuar con un archivo que falle |
| `java -version` no muestra 21 | `JAVA_HOME` no cargado | `source "$HOME/.config/etharyx-lsm/env.sh"` |
| `android sdk list` no muestra los paquetes | `ANDROID_HOME` apunta a otra ruta | Revisar `echo "$ANDROID_HOME"` y la sección 7.2 |
| Aparece la advertencia de `sdkmanager` deprecado | Un script o herramienta antigua usa `sdkmanager` | Sustituir por `android sdk` (sección 7.1) |
| `Could not find com.android.tools.build` | Repositorios no accesibles | Verificar la conexión y reintentar |
| Tareas de ktlint no existen | El plugin no se aplicó | Revisar `app/build.gradle.kts` y reportar en D12 |
| Error de Compose o de versión de Kotlin | Incompatibilidad entre Compose BOM y Kotlin 2.2.10 | Reportar el error completo. Ver `ARCHITECTURE.md` §7 |
