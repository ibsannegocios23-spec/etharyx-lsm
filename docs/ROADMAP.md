# Hoja de ruta de ETHARYX LSM

> Las fechas son orientativas y se ajustarán con el fundador. Cada misión es pequeña y verificable.

## Fase 0: Fundación

**Objetivo:** dejar listo el repositorio, sus documentos y el diagnóstico del entorno.

- [x] Verificar que el directorio corresponde exclusivamente a ETHARYX_LSM.
- [x] Diagnosticar el entorno desde el runtime de OpenCode (Flatpak).
- [x] Crear los archivos fundacionales (`AGENTS.md`, `README.md`, `CONTRIBUTING.md`, `CODE_OF_CONDUCT.md`, `SECURITY.md`, `.gitignore`).
- [x] Crear `docs/MANIFESTO.md`, `docs/ARCHITECTURE.md` y `docs/ROADMAP.md`.
- [x] Revisión arquitectónica 001-B: arquitectura simplificada, licencias propuestas y gobernanza.
- [x] Ratificación 002-A: Apache 2.0 para el código, minSdk 26, identificador `mx.etharyx.lsm`, entorno Toolbox, reportes privados de vulnerabilidades por GitHub.
- [x] Archivo `LICENSE` con texto oficial de Apache 2.0.
- [x] Documentación del entorno de desarrollo (`docs/DEVELOPMENT.md`).
- [x] Revisión de secretos, información personal y contradicciones.
- [x] Primer commit local.
- [x] Preparar el contenedor Toolbox `etharyx-lsm-dev` desde la terminal del host. **Hecho por el fundador.**
- [x] ADB 37.0.0p1 y GitHub CLI 2.104.0 disponibles en el entorno.
- [x] JDK 21 (Eclipse Temurin) operativo en `$HOME/.local/share/etharyx-lsm/jdk21`. Confirmado en laboratorio.
- [x] Gradle 9.6.0 operativo, verificado por SHA-256. Confirmado en laboratorio.
- [x] Android SDK API 36 instalado. Confirmado en laboratorio, con Android CLI 1.1.17123800.
- [x] JDK 21 y ADB operativos en el entorno de desarrollo.
- [ ] Decidir cómo se usará Android Studio (dentro de Toolbox, host o sin GUI). **Pendiente.**
- [ ] Verificar `compileSdk` y `targetSdk` con la documentación oficial vigente.
- [ ] Decidir la licencia de los materiales educativos y audiovisuales.
- [ ] Definir el canal de contacto de conducta (`CODE_OF_CONDUCT.md`).
- [ ] Constituir el primer grupo de personas sordas para gobernanza y validación de contenido.
- [ ] Publicar el repositorio en GitHub y activar reportes privados de vulnerabilidades. **Requiere autorización.**

## Fase 1: Base técnica de la aplicación

**Objetivo:** una app Android vacía que compila, con tema accesible y navegación básica, probada en un dispositivo físico.

- [x] Proyecto Gradle con Kotlin DSL y Version Catalog (`gradle/libs.versions.toml`).
- [x] Módulo único `app` con paquetes `ui`, `domain` y `data`.
- [x] `minSdk` 26, `compileSdk` y `targetSdk` 36, `applicationId` `mx.etharyx.lsm`, `versionName` `0.1.0-alpha`.
- [x] Tema Material Design 3 en español de México, con localeConfig `es-MX`.
- [x] Pantalla provisional de bienvenida con los textos ratificados.
- [x] Prueba unitaria básica (`EstadoValidacionTest`).
- [x] Configuración de ktlint y `.editorconfig`.
- [x] Gradle Wrapper funcional. Confirmado en laboratorio.
- [x] Tareas de ktlint disponibles. Confirmado en laboratorio.
- [x] ktlint revalidado después del formateo.
- [x] Chequeo de metadatos AAR (`:app:checkDebugAarMetadata`) verificado en Toolbox con `compileSdk=36`.
- [x] Compilación `debug` verificada con `./gradlew :app:assembleDebug`.
- [x] Pruebas unitarias reejecutadas con éxito después del formateo.
- [x] Primera ejecución de `0.1.0-alpha` confirmada en un teléfono físico.
- [ ] Prueba de accesibilidad con TalkBack en un teléfono físico.
- [ ] Primer commit del proyecto Android. **Pendiente de revisión del fundador.**

## Fase 2: Modelo de contenido y gobernanza

**Objetivo:** definir cómo se describe el aprendizaje y quién lo valida, antes de llenarlo.

- Esquema JSON de niveles, unidades, lecciones y elementos, con campos `estadoValidacion`, `origen`, `fuente` y descripción textual.
- Validador del esquema con pruebas.
- Un **contenido de ejemplo marcado como `PENDIENTE`**, sin señas reales.
- Proceso documentado de validación con personas sordas y usuarias de LSM.
- Reglas para contenido generado con IA: sin presentarlo como validado sin revisión humana especializada.

## Fase 3: Aprendizaje progresivo

**Objetivo:** navegar niveles y lecciones con prerrequisitos.

- Pantalla de niveles y lista de lecciones.
- Bloqueo de lecciones según prerrequisitos.
- Progreso guardado localmente con Room (pendiente de confirmar).
- Pruebas unitarias de la lógica de prerrequisitos.

## Fase 4: Accesibilidad y pruebas con la comunidad

**Objetivo:** validar la experiencia con personas usuarias reales, en dispositivos físicos.

- Pruebas con personas sordas y usuarias de LSM.
- Auditoría con TalkBack, escalado de fuente y contraste.
- Ajustes de diseño según la retroalimentación recibida.

## Fase 5: Contenido validado

**Objetivo:** incorporar el primer conjunto de contenido LSM validado.

- Fuentes y procesos de validación aprobados por el fundador y la comunidad sorda.
- Autorización escrita para cualquier material audiovisual.
- Marcado de contenido como `VALIDADO` con referencia de quien validó y, si aplica, de la revisión humana especializada.

## Fase 6: Preparación para publicación

**Objetivo:** dejar la app lista para su distribución.

- Licencia de materiales educativos y audiovisuales aprobada (el código ya tiene Apache 2.0).
- Política de privacidad.
- Verificación de `compileSdk` y `targetSdk` con los requisitos vigentes de Google Play.
- Firma de la app con keystore fuera del repositorio.
- Ficha de Google Play Console, sin servicios de pago.
- Pruebas de instalación en dispositivos físicos.

## Fase 7 (futura): Integraciones

- Firebase para sincronización o analítica anónima, solo con autorización y plan gratuito.
- Hilt, convention plugins y modularización, solo si el proyecto lo justifica.

## Fuera de alcance en esta fase

- Publicidad.
- Sistemas financieros, pagos o suscripciones.
- Servicios de pago en Firebase o Google Cloud.

---

## Decisiones pendientes

| # | Tema | Responsable | Estado |
|---|---|---|---|
| D1 | Licencia del código: Apache 2.0 | Fundador | **Ratificada** (002-A) |
| D2 | Licencia de materiales educativos y audiovisuales (separada del código) | Fundador y comunidad sorda | Pendiente |
| D3 | Canal de contacto para conducta (`CODE_OF_CONDUCT.md`) | Fundador | Pendiente |
| D4 | Disponibilidad de JDK 21 y ADB en Toolbox | Fundador | **Verificada:** Eclipse Temurin 21 y ADB 37.0.0p1 operativos |
| D5 | Diagnóstico definitivo del anfitrión | Fundador | **Resuelto parcialmente** (002-A): Fedora 45 Silverblue, 7.4 GiB RAM, KVM disponible |
| D6 | `minSdk` 26 | Fundador | **Ratificada** (002-A) |
| D7 | `compileSdk` y `targetSdk` | Fundador | Pendiente de verificación con requisitos vigentes |
| D8 | Firebase como integración futura: alcance y datos | Fundador | Pendiente, sin plan de pago |
| D9 | Fuentes y proceso de validación del contenido LSM | Fundador y comunidad sorda | Pendiente |
| D10 | Conformación del grupo de gobernanza con personas sordas | Fundador | Pendiente |
| D11 | Publicación en GitHub (repositorio remoto y reportes privados) | Fundador (autorizar) | Pendiente de autorización |
| D12 | Herramienta de análisis estático | Fundador | **Ratificada:** ktlint 15.0.1 |
| D13 | Uso de Android Studio: dentro de Toolbox, en el host o sin GUI | Fundador | Pendiente |
| D14 | Reglas udev para ADB con el teléfono físico | Fundador (autorizar) | Pendiente de verificación |
| D15 | Generación del Gradle Wrapper con distribución oficial de Gradle 9.6.0 verificada por SHA-256 | Fundador | **Resuelta:** opción B. La opción A (paquete `gradle` de Fedora) se descartó para no depender de una versión no controlada |
| D16 | Instalación de Android SDK y paquetes de API 36 | Fundador | **Resuelta** en laboratorio. Herramienta: Android CLI (`android sdk`) |
| D18 | Herramienta de gestión del SDK: `sdkmanager` está deprecado y se usa Android CLI | Fundador | **Ratificada** (003-A). `docs/DEVELOPMENT.md` §7 |
| D17 | Ubicación de herramientas: `$HOME/.local/share/etharyx-lsm/` y SDK en `android-sdk/` | Fundador | **Propuesta aplicada.** Confirmar. Difiere de la ruta por defecto `~/Android/Sdk` de Android Studio |
| D19 | Matriz de dependencias AndroidX para mantener `compileSdk=36` | Fundador | **Aprobada (003-B.1):** Compose BOM 2026.06.01 y Activity Compose 1.12.4. No fijar Core directamente. Chequeo AAR y build `debug` verificados en Toolbox |

## Registro de bloqueos

El registro conserva el diagnóstico original. La generación del Gradle Wrapper, la disponibilidad del SDK 36, el chequeo AAR, la compilación `debug` y la revalidación de ktlint quedaron verificados en Toolbox. La revisión de los requisitos vigentes de Google Play sigue pendiente.

| Fecha | Bloqueo | Impacto | Acción |
|---|---|---|---|
| 10-dic-2026 | Java y ADB no disponibles en el PATH del host; no hay SDK de Android | No se puede compilar la app en el host | Instalar dentro del contenedor Toolbox (D4) |
| 10-dic-2026 | Android Studio no tiene vía de instalación aprobada | Falta entorno gráfico y emulador | Decisión D13 |
| 10-dic-2026 | `gh` no visible en el runtime de OpenCode | No se pueden crear issues ni PR desde terminal | Verificar desde el host o dentro de Toolbox (D4) |
| 10-dic-2026 | El repositorio no tiene remoto | Los reportes privados de GitHub no están activos | Publicar al autorizar (D11) |
| 10-dic-2026 | Sin verificación de `compileSdk` y `targetSdk` | No se pueden fijar valores de build | Verificar con documentación oficial (D7) |
| 10-dic-2026 | El runtime de OpenCode no tiene JDK, así que Gradle no puede ejecutarse aquí | El proyecto no se ha compilado ni probado | Ejecutar los comandos de `docs/DEVELOPMENT.md` dentro de Toolbox |
| 10-dic-2026 | Faltan `gradlew` y `gradle-wrapper.jar`, que son binarios generados localmente | No se puede invocar Gradle del proyecto | Generarlos con D15 |
| 10-dic-2026 | Android SDK no instalado en Toolbox | Build de Android imposible sin `platforms;android-36` | Instalar con D16 |
| 10-dic-2026 | `:app:checkDebugAarMetadata` detectó 13 incompatibilidades AndroidX con `compileSdk=36`; entre ellas Compose 1.13.1, Material 3 1.5.0 y Core 1.19.0 requieren API 37 o superior | El chequeo AAR no permite continuar con las versiones actuales | En 003-B.1 se aprobó Compose BOM 2026.06.01 y Activity Compose 1.12.4; mantener compileSdk/targetSdk 36 y minSdk 26 |
| 10-dic-2026 | Compatibilidad del grafo AndroidX tras reducir BOM y Activity Compose | Se desconoce la selección final de transitivas; el build aún no está verificado | En Toolbox ejecutar `:app:dependencyInsight` para Core y `:app:checkDebugAarMetadata`; mantener estado pendiente hasta revisar toda la salida |
| 10-dic-2026 | Compatibilidad de ktlint con Kotlin integrado: resuelta por notas de release (14.1.0) | Riesgo bajo | Confirmar con `./gradlew :app:tasks --all` |
| 10-dic-2026 | OpenJDK 21 no disponible por DNF en Fedora 45 | Requiere otra fuente | Eclipse Temurin 21.0.13.1+2, verificado por SHA-256 (`docs/DEVELOPMENT.md` §5) |
| 10-dic-2026 | Primera ejecución de `ktlintCheck`: **BUILD FAILED** con seis infracciones de estilo | Bloquea la verificación de estilo | Correcciones de 003-A: `DataLayer.kt` eliminado, `.editorconfig` con `ktlint_function_naming_ignore_when_annotated_with = Composable`, expresiones multilínea reescritas en `Theme.kt` y `WelcomeScreen.kt`. Pendiente de verificación |
| 10-dic-2026 | Seis infracciones documentadas sin la salida completa de ktlint | Las correcciones son inferidas por regla, no por línea | Pegar la salida completa de `./gradlew :app:ktlintCheck` para confirmar |
