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
- [ ] Preparar el contenedor Toolbox `etharyx-lsm` desde la terminal del host. **En curso por el fundador.**
- [ ] Instalar JDK 21 y ADB dentro del contenedor. **Requiere autorización.**
- [ ] Decidir cómo se usará Android Studio (dentro de Toolbox, host o sin GUI). **Pendiente.**
- [ ] Verificar `compileSdk` y `targetSdk` con la documentación oficial vigente.
- [ ] Decidir la licencia de los materiales educativos y audiovisuales.
- [ ] Definir el canal de contacto de conducta (`CODE_OF_CONDUCT.md`).
- [ ] Constituir el primer grupo de personas sordas para gobernanza y validación de contenido.
- [ ] Publicar el repositorio en GitHub y activar reportes privados de vulnerabilidades. **Requiere autorización.**

## Fase 1: Base técnica de la aplicación

**Objetivo:** una app Android vacía que compila, con tema accesible y navegación básica, probada en un dispositivo físico.

- Generar el proyecto con Gradle Kotlin DSL, Version Catalog y Gradle Wrapper.
- Módulo único `app` con paquetes `ui`, `domain` y `data`.
- `minSdk` 26 (pendiente de aprobación). `compileSdk` y `targetSdk` según verificación vigente.
- Tema Material Design 3 en español de México.
- Pantalla de bienvenida accesible, probada con TalkBack en dispositivo físico.
- Configurar ktlint y `.editorconfig`.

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
| D4 | Instalación de JDK 21 y ADB dentro de Toolbox | Fundador (autorizar) | Pendiente de autorización |
| D5 | Diagnóstico definitivo del anfitrión | Fundador | **Resuelto parcialmente** (002-A): Fedora 45 Silverblue, 7.4 GiB RAM, KVM disponible |
| D6 | `minSdk` 26 | Fundador | **Ratificada** (002-A) |
| D7 | `compileSdk` y `targetSdk` | Fundador | Pendiente de verificación con requisitos vigentes |
| D8 | Firebase como integración futura: alcance y datos | Fundador | Pendiente, sin plan de pago |
| D9 | Fuentes y proceso de validación del contenido LSM | Fundador y comunidad sorda | Pendiente |
| D10 | Conformación del grupo de gobernanza con personas sordas | Fundador | Pendiente |
| D11 | Publicación en GitHub (repositorio remoto y reportes privados) | Fundador (autorizar) | Pendiente de autorización |
| D12 | Herramienta de análisis estático | Fundador | Propuesta: ktlint |
| D13 | Uso de Android Studio: dentro de Toolbox, en el host o sin GUI | Fundador | Pendiente |
| D14 | Reglas udev para ADB con el teléfono físico | Fundador (autorizar) | Pendiente de verificación |

## Registro de bloqueos

| Fecha | Bloqueo | Impacto | Acción |
|---|---|---|---|
| 10-dic-2026 | Java y ADB no disponibles en el PATH del host; no hay SDK de Android | No se puede compilar la app en el host | Instalar dentro del contenedor Toolbox (D4) |
| 10-dic-2026 | Android Studio no tiene vía de instalación aprobada | Falta entorno gráfico y emulador | Decisión D13 |
| 10-dic-2026 | `gh` no visible en el runtime de OpenCode | No se pueden crear issues ni PR desde terminal | Verificar desde el host o dentro de Toolbox (D4) |
| 10-dic-2026 | El repositorio no tiene remoto | Los reportes privados de GitHub no están activos | Publicar al autorizar (D11) |
| 10-dic-2026 | Sin verificación de `compileSdk` y `targetSdk` | No se pueden fijar valores de build | Verificar con documentación oficial (D7) |
