# AGENTS.md

Instrucciones para agentes de IA y asistentes de código que trabajen en **ETHARYX LSM**.
Son de cumplimiento obligatorio. Los humanos colaboradores también deben seguirlas.

## 1. Contexto del proyecto

- **Nombre:** ETHARYX LSM (Lengua de Señas Mexicana).
- **Naturaleza:** proyecto Open Source.
- **Fundación:** 10 de diciembre de 2026.
- **Fundador y responsable:** Ibsan.
- **Propósito:** facilitar el aprendizaje gratuito y progresivo de la Lengua de Señas Mexicana.
- **Filosofía:** Dar. Aportar. Contribuir. Incluir.
- **Eslogan:** El conocimiento no debería tener barreras.

Consulta `docs/MANIFESTO.md` antes de proponer cambios de alcance o de producto.

## 2. Stack autorizado

- Sistema: Fedora Linux.
- Lenguaje: Kotlin.
- UI: Jetpack Compose con Material Design 3.
- Build: Gradle con Kotlin DSL (`*.gradle.kts`).
- Integración futura: Firebase (solo cuando el fundador lo autorice, sin plan de pago).
- Control de versiones: Git y GitHub.
- Distribución: Google Play Console (en fases posteriores).

No introduzcas tecnologías, frameworks o servicios fuera de este stack sin aprobación explícita del fundador.

### Arquitectura inicial

- Un único módulo Android: `app`, con paquetes `ui`, `domain` y `data`.
- Identificador de aplicación: `mx.etharyx.lsm`.
- `minSdk`: 26 (ratificado). `compileSdk` y `targetSdk` se confirman con los requisitos vigentes antes de fijarlos.
- Hilt, convention plugins y modularización Gradle avanzada están **pospuestos**. No los introduzcas sin aprobación.
- Análisis estático: ktlint.
- Pruebas prioritarias en un dispositivo Android físico. El emulador es apoyo.

### Entorno de desarrollo

- La compilación y las herramientas del proyecto se usan dentro de un **contenedor Toolbox** (`etharyx-lsm-dev`) sobre Fedora 45 Silverblue. Ver `docs/DEVELOPMENT.md`.
- **No** instales dependencias desde Flatpak para el desarrollo.
- **No** modifiques el sistema anfitrión. Java y ADB no están en el host y se instalarán solo dentro de Toolbox, con autorización.
- OpenCode se ejecuta dentro de un runtime **Flatpak** (`ai.opencode.opencode`). Desde ese runtime no se ven con fiabilidad las herramientas del host ni del contenedor. Los diagnósticos hechos desde allí son parciales y deben indicarse como tales.

## 3. Reglas obligatorias

### Contenido lingüístico

- **No inventes contenido lingüístico ni señas.** Todo contenido de LSM (vocabulario, gramática, descripciones de señas) debe provenir de fuentes validadas por la comunidad sorda y aprobadas por el fundador.
- Marca explícitamente como `PENDIENTE DE VALIDACIÓN` cualquier texto lingüístico que aún no haya sido revisado.
- **No incorpores contenido audiovisual** (videos, imágenes, GIF, audio) sin autorización escrita de su titular.
- **Contenido generado con inteligencia artificial:** ningún contenido generado mediante IA puede presentarse como material lingüístico validado sin revisión humana especializada, que debe incluir a personas usuarias de LSM. Todo contenido de IA sin revisión se marca como `PENDIENTE` y `IA_NO_REVISADA`.

### Seguridad y secretos

- **No incluyas credenciales ni secretos** en el repositorio: claves API, `google-services.json`, keystores (`.jks`, `.keystore`), tokens, contraseñas ni `local.properties`.
- Usa variables de entorno o archivos ignorados por Git.

### Servicios y dependencias

- **No actives servicios de pago** (Firebase en plan Blaze, facturación de Google Cloud, Play Console con cargos, etc.).
- **No instales dependencias del sistema** (paquetes `dnf`, SDKs, JDKs, Android Studio, Flatpaks) sin autorización del fundador. Si se requieren, documenta el comando propuesto y espera la confirmación.
- Las dependencias de Gradle sí pueden añadirse, pero deben justificarse en el PR y ser compatibles con el stack.

### Publicación y Git

- **No publiques archivos ni hagas `push` remoto** sin autorización explícita.
- No reescribas historial (`rebase`, `push --force`, `reset --hard`) en `main` sin autorización.
- Los commits deben tener mensajes claros en español o inglés, en modo imperativo.

### Licencia

- **Código fuente:** Apache License 2.0, ratificada por el fundador. El archivo `LICENSE` en la raíz contiene el texto oficial. No lo modifiques.
- **Materiales educativos y audiovisuales:** tienen un régimen **separado** del código. Su licencia aún **no está definida**. No les apliques la licencia Apache 2.0 ni otra licencia sin aprobación del fundador y de la comunidad sorda.
- No cambies la licencia del código ni añadas otra licencia sin aprobación explícita del fundador.

### Alcance

- **No implementes publicidad ni sistemas financieros** (pagos, suscripciones, monetización, anuncios) en esta fase.

## 4. Principios de código

- **Código limpio, modular, documentado y mantenible.** Funciones pequeñas, responsabilidades separadas, nombres descriptivos.
- **Comentarios solo cuando aportan información que el código no expresa.** Documenta APIs públicas y decisiones no obvias.
- **Accesibilidad desde el diseño inicial:** soporte de TalkBack, `contentDescription` en íconos, tamaños de toque mínimos de 48dp, contraste suficiente, escalado de fuente y ninguna información transmitida solo por audio.
- **Aprendizaje progresivo** como eje central: el contenido se organiza en niveles y lecciones con prerrequisitos.
- **Interfaz en español de México.** Usa "tú" en textos de la app, evita regionalismos ajenos al público mexicano y no uses lenguaje excluyente.
- **Ética y gobernanza de la comunidad sorda:** la comunidad sorda participa en la gobernanza y en la validación del contenido educativo, con voz en las decisiones de contenido y de experiencia de usuario. Nunca hables por ella sin fuentes ni sin su participación.

## 5. Forma de trabajo para agentes

1. **Trabaja por etapas pequeñas y verificables.** Cada cambio debe poder revisarse y probarse por separado.
2. **Explica las decisiones técnicas importantes** al fundador, con sus alternativas y su costo.
3. **Registra los bloqueos** en `docs/ROADMAP.md` (sección "Decisiones pendientes") o en el issue correspondiente.
4. **Antes de actuar sobre algo irreversible** (instalar, publicar, borrar, hacer push), pide confirmación.
5. **Mantén la documentación sincronizada:** si cambias arquitectura, actualiza `docs/ARCHITECTURE.md`; si cambias alcance, actualiza `docs/ROADMAP.md`.
6. **No generes la aplicación Android** fuera de la misión que el fundador autorice.

## 6. Estructura del repositorio

```
ETHARYX_LSM/
├── AGENTS.md              Este archivo
├── README.md              Presentación pública
├── CONTRIBUTING.md        Guía para colaboradores
├── CODE_OF_CONDUCT.md     Código de conducta
├── SECURITY.md            Política de seguridad
├── .gitignore             Exclusiones de Git
├── LICENSE                Apache License 2.0 (código fuente)
└── docs/
    ├── MANIFESTO.md       Propósito y principios
    ├── ARCHITECTURE.md    Arquitectura técnica
    ├── DEVELOPMENT.md     Entorno de desarrollo basado en Toolbox
    └── ROADMAP.md         Hoja de ruta y decisiones pendientes
```

La estructura de código Android se definirá en una misión posterior, según `docs/ARCHITECTURE.md`.

## 7. Qué hacer ante una duda

- Si una instrucción entra en conflicto con este archivo, **prevalece este archivo** y se consulta al fundador.
- Si falta información de contenido lingüístico, **no la completes**: márcala como pendiente.
- Si una acción no está clara en su impacto, **detente y pregunta**.
