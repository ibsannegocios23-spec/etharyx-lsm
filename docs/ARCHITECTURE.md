# Arquitectura de ETHARYX LSM

> **Estado:** propuesta revisada (Misión 001-B). Ninguna parte de esta arquitectura está implementada todavía. Las decisiones marcadas como **pendientes** requieren aprobación del fundador.

## 1. Objetivos técnicos

1. **Aplicación Android nativa** con Kotlin y Jetpack Compose.
2. **Simplicidad inicial:** un único módulo Android, `app`, con paquetes internos bien separados.
3. **Accesibilidad desde el diseño** (TalkBack, escalado de fuente, objetivos táctiles amplios, contraste).
4. **Aprendizaje progresivo** como eje del modelo de datos y de la navegación.
5. **Contenido separado del código**, para que las personas validadoras revisen lecciones sin tocar la lógica.
6. **Sin costos ni servicios de pago** en el arranque.

## 2. Stack

| Capa | Tecnología | Estado |
|---|---|---|
| Lenguaje | Kotlin | Aprobado |
| UI | Jetpack Compose + Material Design 3 | Aprobado |
| Build | Gradle con Kotlin DSL y Version Catalog (`gradle/libs.versions.toml`) | Aprobado |
| Asincronía | Coroutines y Flow | Propuesto |
| Navegación | Navigation Compose | Propuesto |
| Persistencia local | Room (progreso del usuario) | Propuesto, pendiente de confirmar en Misión 003 |
| Preferencias | DataStore | Propuesto |
| Análisis estático | ktlint | Propuesto |
| Pruebas | JUnit, Compose UI Test y pruebas en dispositivo físico | Propuesto |
| Inyección de dependencias | Hilt | **Pospuesto** (ver sección 10) |
| Backend | Firebase | **Integración futura**, sin plan de pago (ver sección 9) |

## 3. Estructura: un único módulo `app`

Se usa un solo módulo Gradle, `app`, con paquetes internos. La separación se hace por convención de paquetes y por reglas de dependencia documentadas, no por módulos Gradle.

```
app/
└── src/main/java/mx/etharyx/lsm/   (paquete base propuesto; pendiente de confirmar)
    ├── ui/        Pantallas, componentes Compose, tema Material 3, navegación
    ├── domain/    Modelos y casos de uso en Kotlin puro (sin dependencias de Android)
    └── data/      Repositorios, persistencia local y fuentes de contenido
```

### Reglas de dependencia

- `ui` depende de `domain`. **No** accede directamente a `data`.
- `domain` **no importa** nada de `android.*`, `androidx.*` ni de `ui` o `data`. Debe poder probarse en la JVM.
- `data` implementa las interfaces (repositorios) definidas en `domain`.
- Quien crea las implementaciones de `data` y las entrega a `ui` es el punto de entrada de la app (`MainActivity` o una fábrica simple). Sin inyección de dependencias automática en esta fase.

Estas reglas se verifican en revisión de PR. Si el proyecto crece, se evaluará separar en módulos (sección 10).

### Patrón de presentación

- Un `ViewModel` por pantalla.
- Estado inmutable (`data class UiState`) expuesto como `StateFlow`.
- Eventos de usuario mediante `sealed interface UiEvent` o funciones explícitas.
- Composables sin estado (*stateless*) siempre que sea posible.

## 4. Modelo de contenido (aprendizaje progresivo)

El contenido de LSM **no se codifica en Kotlin**. Vive en archivos de datos versionados (propuesta: JSON en `app/src/main/assets/`, pendiente de confirmar) y pasa por un proceso de validación con participación de la comunidad sorda.

Jerarquía propuesta:

```
Nivel  →  Unidad  →  Lección  →  Elemento
```

- **Nivel:** etapa de aprendizaje (por ejemplo, "Nivel 1: Fundamentos").
- **Unidad:** tema dentro de un nivel.
- **Lección:** conjunto de elementos con un objetivo claro.
- **Elemento:** unidad mínima de contenido (una seña, una regla, un ejercicio).

Cada elemento debe incluir:

- `id` estable.
- `prerequisitos`: ids de elementos previos.
- `estadoValidacion`: `PENDIENTE` | `VALIDADO`, con fecha y referencia de quien validó.
- `origen`: `HUMANO` | `IA_REVISADA` | `IA_NO_REVISADA`, para trazar cómo se generó el contenido.
- `fuente`: referencia verificable.
- Descripción textual accesible, obligatoria aunque exista material audiovisual.
- Recurso audiovisual opcional, solo con licencia o autorización escrita registrada.

### Reglas de validación

- Un elemento `PENDIENTE` **no se muestra** como contenido validado en la app.
- **Ningún contenido generado mediante inteligencia artificial** puede presentarse como material lingüístico validado sin revisión humana especializada, que debe incluir a personas usuarias de LSM. El campo `origen` y el `estadoValidacion` deben registrar esa revisión.
- Un elemento generado por IA sin revisión queda como `IA_NO_REVISADA` y `PENDIENTE`.

## 5. Accesibilidad

- Cada elemento visual tiene su descripción textual.
- Compatibilidad con TalkBack (`semantics`, orden de foco lógico).
- Objetivos táctiles de mínimo 48dp.
- Tipografía escalable según la preferencia del sistema.
- Contraste mínimo WCAG AA.
- Ninguna información transmitida solo por audio.
- Verificación manual con TalkBack en dispositivo físico. Automatización de pruebas de accesibilidad: pendiente de definir.

## 6. Persistencia y datos del usuario

- Progreso local en **Room**, en fase de diseño. Sin cuenta obligatoria.
- Preferencias en **DataStore**.
- Se recolecta lo mínimo necesario. No hay rastreo publicitario.
- Ningún dato sale del dispositivo en esta fase.

## 7. Configuración de compilación

Configuración generada en la Misión 002-B (**sin compilar aún**):

- `settings.gradle.kts` con un único `include(":app")`.
- `build.gradle.kts` de la raíz, con plugins declarados y sin aplicar, y `app/build.gradle.kts`.
- `gradle/libs.versions.toml` como catálogo central de versiones.
- `gradle.properties` con valores no sensibles únicamente.
- `gradle/wrapper/gradle-wrapper.properties` con la versión y el checksum de Gradle 9.6.0. El wrapper binario (`gradlew`, `gradle-wrapper.jar`) se genera dentro de Toolbox (ver `docs/DEVELOPMENT.md`).
- **Sin `build-logic` ni convention plugins** en esta fase.
- Identificador de aplicación (`applicationId` y `namespace`): `mx.etharyx.lsm`.
- Kotlin integrado en AGP 9. No se aplica `org.jetbrains.kotlin.android`.
- Compilación y pruebas dentro del contenedor Toolbox (ver `docs/DEVELOPMENT.md`).

Estructura de código generada:

```
app/src/main/java/mx/etharyx/lsm/
├── MainActivity.kt          Punto de entrada (ComponentActivity + Compose)
├── ui/theme/Theme.kt        Tema Material 3 (color dinámico en Android 12+)
├── ui/welcome/WelcomeScreen.kt  Pantalla provisional de bienvenida
└── domain/EstadoValidacion.kt   Estado de validación y regla de mostrabilidad
                                 (el paquete data/ se creará con el primer repositorio)
app/src/test/java/mx/etharyx/lsm/domain/EstadoValidacionTest.kt   Prueba unitaria
app/src/main/res/          Textos en español de México, tema y localeConfig es-MX
```

Parámetros de SDK:

| Parámetro | Valor | Estado |
|---|---|---|
| `minSdk` | **26** | Ratificado. |
| `compileSdk` | **36** | Ratificado. AGP 9.5 soporta hasta API 37. |
| `targetSdk` | **36** | Ratificado. Revisar con la política vigente de Google Play antes de publicar. |

Matriz de versiones aprobada en la Misión 003-B.1. Los requisitos de AAR se contrastaron con documentación oficial y metadatos de Google Maven; **la compatibilidad del grafo completo y del build sigue pendiente de validación en Toolbox**.

| Componente | Versión | Fuente de verificación |
|---|---|---|
| AGP | 9.5.3 | Release notes de AGP; Google Maven |
| Gradle | 9.6.0 | Matriz de AGP 9.5 (mínimo y por defecto); `services.gradle.org` |
| Kotlin Gradle Plugin | 2.2.10 | Guía de Kotlin integrado en AGP 9.0–9.5 |
| Plugin Compose | 2.2.10 | Gradle Plugin Portal, misma versión que KGP |
| Compose BOM | **2026.06.01** | Google Maven: asigna Compose 1.11.4 y Material 3 1.4.0; pendiente validar el grafo resuelto |
| activity-compose | **1.12.4** | Google Maven; AAR requiere `minCompileSdk=36` |
| AndroidX Core | **Sin pin directo** | El laboratorio resolvió Core 1.19.0, incompatible con API 36. Se verificará la versión transitiva después del cambio; Core 1.17.0 tiene `minCompileSdk=36` |
| ktlint (plugin) | 15.0.1 | Gradle Plugin Portal |
| JUnit | 4.13.2 | Maven Central |

### Matriz de compatibilidad y validación (003-B.1)

| Par | Estado | Evidencia |
|---|---|---|
| AGP 9.5.3 ↔ Gradle 9.6.0 | **Compatible** | Gradle 9.6.0 es el mínimo y el valor por defecto de AGP 9.5 |
| AGP 9.5.3 ↔ JDK 21 | **Compatible** | AGP 9.5 exige JDK 17 como mínimo |
| AGP 9.5.3 ↔ Kotlin 2.2.10 | **Compatible** | AGP 9.0–9.5 integra KGP 2.2.10 como versión por defecto y mínima |
| Kotlin 2.2.10 ↔ plugin Compose 2.2.10 | **Compatible** | Ambos en la misma versión. El plugin de Compose exige versión exacta de Kotlin |
| Compose BOM 2026.06.01 ↔ Compose 1.11.4 / Material 3 1.4.0 | **Metadatos consultados; build pendiente** | El BOM oficial asigna esas versiones. Los AAR inspeccionados requieren API 34–35, por debajo de `compileSdk=36`; falta validar todas las transitivas y ejecutar el build |
| activity-compose 1.12.4 ↔ `compileSdk=36` | **Metadatos consultados; build pendiente** | Sus AAR requieren `minCompileSdk=36`; falta validar el grafo completo |
| AndroidX Core 1.19.0 ↔ `compileSdk=36` | **Incompatible confirmada en laboratorio** | El AAR requiere `minCompileSdk=37`. No se añade un pin directo en 003-B.1 |
| AndroidX Core transitivo tras actualizar BOM y Activity Compose | **Pendiente de validación** | Revisar con `dependencyInsight`; Core 1.17.0 requiere API 36 si fuera necesario definir un límite posteriormente |
| AGP 9.5.3 ↔ ktlint plugin 15.0.1 | **Operativo** | Las tareas de ktlint existen y `ktlintCheck` se ejecutó. Quedan seis infracciones de estilo (003-A) |
| ktlint ↔ Compose | **Configurado** | `.editorconfig` define `ktlint_function_naming_ignore_when_annotated_with = Composable`, la propiedad documentada por ktlint desde 1.0.1 |
| JDK 21 ↔ Gradle 9.6.0 | **Compatible** | Gradle 9.6.0 soporta JDK 21 |

La Misión 003-B.1 reduce el BOM y Activity Compose para mantener API 36. No se declaran resueltos los requisitos transitivos ni la compilación hasta obtener resultados reales de Toolbox. No cambiar Kotlin, AGP, Gradle ni los niveles de SDK para corregir estos errores.

## 8. Calidad y pruebas

- **Análisis estático:** **ktlint** mediante el plugin `org.jlleitschuh.gradle.ktlint`, tarea `./gradlew :app:ktlintCheck`. Reglas en `.editorconfig` (estilo `ktlint_official`). **Riesgo abierto:** el plugin no se ha probado con Kotlin integrado de AGP 9; verificar en la primera ejecución.
- **Pruebas unitarias** de `domain` y `data` en JVM (JUnit).
- **Pruebas de UI** con Compose UI Test para flujos críticos (primer uso, avance de lección).
- **Prioridad de pruebas en dispositivo Android físico.** Emulador solo como apoyo. Las pruebas de TalkBack, escalado de fuente, rendimiento y orientación se hacen en un teléfono real.
- **Integración continua:** GitHub Actions, sin costo, pendiente de definir.

## 9. Seguridad, secretos y Firebase

- Ningún secreto en el repositorio (ver `AGENTS.md`).
- Las claves de firma de la app viven fuera del repositorio.
- Configuración sensible mediante `local.properties` o variables de entorno, ignorados por Git.
- **Firebase** se considera una **integración futura**, por ejemplo para sincronizar progreso o para analítica anónima. Requiere aprobación previa, uso exclusivo del plan gratuito y un documento de alcance que describa qué datos se envían.
- Dependencias revisadas antes de incorporarse.

## 10. Diferido a fases posteriores

Se pospone deliberadamente para no sobrecargar la fase inicial:

- **Hilt** y otra inyección de dependencias. Se evaluará cuando existan suficientes repositorios y ViewModels para justificarlo.
- **Convention plugins** (`build-logic/`) y **modularización Gradle** avanzada. Se evaluarán cuando el número de módulos lo justifique. Si la app se divide en el futuro, la separación por paquetes facilitará el cambio.

## 11. Decisiones de arquitectura

| # | Decisión | Estado | Detalle |
|---|---|---|---|
| A1 | Estructura de módulos | **Ratificada** | Un único módulo `app` con paquetes `ui`, `domain`, `data` |
| A2 | Inyección de dependencias | **Pospuesta** | Sin Hilt en fase inicial |
| A3 | Formato del contenido | Propuesta | JSON versionado en `assets/`, pendiente de confirmar |
| A4 | minSdk | **Ratificada** | 26 |
| A5 | compileSdk / targetSdk | **Ratificadas** | 36. Revisar política de Google Play antes de publicar |
| A6 | Análisis estático | **Ratificada** | ktlint 15.0.1 (plugin Gradle) |
| A7 | Backend | Integración futura | Firebase solo con autorización y plan gratuito |
| A8 | Convention plugins y modularización | **Pospuestas** | Evaluar cuando el proyecto crezca |
| A9 | Identificador de aplicación | **Ratificado** | `mx.etharyx.lsm` |
| A10 | Licencia del código | **Ratificada** | Apache License 2.0 |
| A11 | Entorno de compilación | **Ratificado** | Contenedor Toolbox `etharyx-lsm-dev` sobre Fedora 45 Silverblue |
| A12 | Matriz AndroidX compatible con `compileSdk=36` | **Aprobada; pendiente de validación** | Compose BOM 2026.06.01 y Activity Compose 1.12.4; no fijar AndroidX Core directamente. Ver 003-B.1 y `docs/ROADMAP.md` |
