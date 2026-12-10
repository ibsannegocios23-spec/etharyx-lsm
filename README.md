# ETHARYX LSM

> **El conocimiento no debería tener barreras.**

ETHARYX LSM es un proyecto **Open Source** para facilitar el aprendizaje **gratuito y progresivo** de la **Lengua de Señas Mexicana (LSM)**.

Fundado el 10 de diciembre de 2026 por **Ibsan Hernandez Martinez**.

**Colaborador de IA:** Zenthrix.

> **Estado: `0.1.0-alpha` experimental.** La app Android compila y su primera ejecución se confirmó en un teléfono físico. Esta versión incluye una pantalla de bienvenida provisional. La validación del contenido educativo con participación de la comunidad sorda forma parte de la siguiente fase. Consulta la [hoja de ruta](docs/ROADMAP.md).

## Filosofía

**Dar. Aportar. Contribuir. Incluir.**

Lee el [manifiesto del proyecto](docs/MANIFESTO.md) para conocer el propósito, los principios y el compromiso con la comunidad sorda.

## Objetivos

- Ofrecer un camino de aprendizaje de LSM **gratuito**, sin publicidad y sin muros de pago.
- Organizar el contenido en **niveles progresivos**, con prerrequisitos claros.
- Diseñar desde el inicio para la **accesibilidad**: pensada para personas sordas, con y sin discapacidad, y para quienes aprenden.
- Construir el contenido junto con la **comunidad sorda**, que participa en las decisiones.

## Principios

- **Contenido validado.** No se inventan señas. Todo contenido lingüístico proviene de fuentes validadas por la comunidad sorda.
- **Sin contenido audiovisual sin autorización.** Ningún video, imagen o audio se incluye sin permiso escrito de su titular.
- **Sin secretos en el repositorio.** Credenciales y archivos sensibles quedan fuera de Git.
- **Español de México.** La interfaz se escribe en español de México.

## Stack tecnológico

| Área | Tecnología |
|---|---|
| Sistema de desarrollo | Fedora Linux |
| Lenguaje | Kotlin |
| Interfaz | Jetpack Compose + Material Design 3 |
| Build | Gradle (Kotlin DSL) |
| Arquitectura inicial | Un único módulo `app` (paquetes `ui`, `domain`, `data`) |
| Identificador de aplicación | `mx.etharyx.lsm` |
| Versión mínima de Android | 26 |
| Entorno de desarrollo | Contenedor Toolbox sobre Fedora 45 Silverblue |
| Análisis estático | ktlint *(propuesto)* |
| Integración futura | Firebase *(solo con autorización, sin plan de pago)* |
| Control de versiones | Git y GitHub |
| Distribución | Google Play Console *(fase posterior)* |

## Documentación

- [`docs/MANIFESTO.md`](docs/MANIFESTO.md): propósito y principios.
- [`docs/ARCHITECTURE.md`](docs/ARCHITECTURE.md): arquitectura técnica propuesta.
- [`docs/DEVELOPMENT.md`](docs/DEVELOPMENT.md): entorno de desarrollo con Toolbox y comandos de compilación.
- [`docs/ROADMAP.md`](docs/ROADMAP.md): hoja de ruta y decisiones pendientes.
- [`AGENTS.md`](AGENTS.md): reglas para agentes de IA y asistentes de código.
- [`CONTRIBUTING.md`](CONTRIBUTING.md): cómo colaborar.
- [`CODE_OF_CONDUCT.md`](CODE_OF_CONDUCT.md): convivencia en la comunidad.
- [`SECURITY.md`](SECURITY.md): cómo reportar vulnerabilidades.

## Cómo participar

Lee [`CONTRIBUTING.md`](CONTRIBUTING.md). Las personas sordas, usuarias de LSM, docentes, desarrolladores, diseñadores y traductores son bienvenidas. Su experiencia tiene prioridad en las decisiones sobre contenido y experiencia de usuario.

## Licencia

El **código fuente** se distribuye bajo la **Apache License 2.0**. Consulta el archivo [`LICENSE`](LICENSE).

Los **materiales educativos y audiovisuales** tienen un régimen de licencia separado del código. Su licencia aún no está definida. Ningún video, imagen o audio se publica sin autorización escrita de su titular.

---

*Dar. Aportar. Contribuir. Incluir.*
