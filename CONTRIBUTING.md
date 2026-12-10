# Guía de contribución

¡Gracias por tu interés en ETHARYX LSM! Este proyecto existe para que aprender Lengua de Señas Mexicana sea gratuito y accesible. Cada aportación, grande o pequeña, acerca ese objetivo.

Antes de contribuir, lee:

- [`docs/MANIFESTO.md`](docs/MANIFESTO.md)
- [`AGENTS.md`](AGENTS.md)
- [`CODE_OF_CONDUCT.md`](CODE_OF_CONDUCT.md)

## Formas de contribuir

- **Personas sordas y usuarias de LSM:** validar contenido, proponer lecciones y revisar la experiencia de usuario. Su voz tiene prioridad en las decisiones de contenido.
- **Docentes e intérpretes de LSM:** proponer estructura pedagógica y revisar la progresión de niveles.
- **Desarrolladores Android/Kotlin:** implementar funcionalidades, pruebas y mejoras de accesibilidad.
- **Diseñadores:** interfaces accesibles con Material Design 3.
- **Traductores y redactores:** textos en español de México claros y sin barreras.
- **Reportes:** reportar errores, problemas de accesibilidad o dudas de documentación mediante *issues*.

## Reglas de contenido lingüístico

1. **No inventes señas ni contenido de LSM.** Si no tienes una fuente validada, abre un *issue* en lugar de añadirlo.
2. Marca cualquier texto pendiente de revisión como `PENDIENTE DE VALIDACIÓN`.
3. **No incluyas videos, imágenes, GIF o audio** sin autorización escrita de su titular. Indica siempre la fuente y la licencia.
4. **Contenido generado con IA:** no se presenta como validado sin revisión humana especializada, que debe incluir a personas usuarias de LSM. Indícalo en el PR.

## Licencias

- El **código fuente** se distribuye bajo la Apache License 2.0 (archivo `LICENSE`). Al contribuir, tu aportación se publica bajo esa licencia.
- Los **materiales educativos y audiovisuales** se rigen por una licencia separada, aún no definida. No los mezcles con el código ni les apliques la licencia Apache 2.0.
- No cambies el archivo `LICENSE` ni añadas otra licencia sin aprobación del fundador.

## Flujo de trabajo

1. **Abre un *issue*** describiendo el problema o la propuesta antes de trabajar en cambios grandes.
2. **Crea una rama** desde `main` con un nombre descriptivo:
   - `feat/nombre-corto` para funcionalidades.
   - `fix/nombre-corto` para correcciones.
   - `docs/nombre-corto` para documentación.
   - `a11y/nombre-corto` para accesibilidad.
3. **Haz cambios pequeños y enfocados.** Un PR debe resolver una sola cosa.
4. **Escribe mensajes de commit claros** en modo imperativo, por ejemplo: `Añade pantalla de bienvenida accesible`.
5. **Abre un *Pull Request*** completando la descripción, el impacto y cómo probarlo.
6. **Espera la revisión.** El fundador o los mantenedores aprobarán los cambios.

> Nota: por ahora, los cambios no se publican ni se integran sin autorización del fundador.

### Comandos de Git para contribuir

Crea un fork de [ETHARYX LSM](https://github.com/ibsannegocios23-spec/etharyx-lsm).
Sustituye `TU_USUARIO` por tu usuario de GitHub. `origin` es tu fork y
`upstream` es el repositorio oficial.

```bash
git clone https://github.com/TU_USUARIO/etharyx-lsm.git
cd etharyx-lsm
git remote add upstream https://github.com/ibsannegocios23-spec/etharyx-lsm.git
git fetch upstream --tags
git switch --no-track -c feat/nombre-corto upstream/main
```

Después de editar, revisa los cambios y valida dentro de `etharyx-lsm-dev`.

```bash
git status --short
git diff
./gradlew :app:assembleDebug :app:testDebugUnitTest :app:ktlintCheck
```

Sustituye `RUTA_DEL_ARCHIVO` por los archivos del cambio. Revisa lo que vas a incluir antes de registrar el commit.

```bash
git add -- RUTA_DEL_ARCHIVO
git diff --cached --check
git diff --cached
git commit -m "feat: describe el cambio"
git push -u origin HEAD
```

Abre un pull request hacia `ibsannegocios23-spec/etharyx-lsm:main`. Describe qué cambió y cómo lo probaste.

### Identificar la versión que estás probando

`v0.1.0-alpha` identifica la primera prerelease de código fuente. `58a1a53` identifica el prototipo de cuatro pantallas que se probó en un teléfono Android.

```bash
git show --stat v0.1.0-alpha
git show --stat 58a1a53
```

## Estándares de código

- Kotlin idiomático y Jetpack Compose con Material Design 3.
- Gradle con Kotlin DSL (`*.gradle.kts`).
- Funciones y clases pequeñas, con responsabilidades claras.
- Documenta las APIs públicas y las decisiones no obvias. Evita comentarios que repitan el código.
- Nombres de código en inglés o español de forma consistente dentro del módulo; textos de interfaz siempre en español de México.
- Respeta las reglas de dependencia entre paquetes: `ui` → `domain` ← `data`. `domain` no importa Android.
- No introduzcas dependencias sin justificarlas en el PR. Hilt y la modularización avanzada están pospuestos.
- Ejecuta `./gradlew :app:ktlintCheck` y `./gradlew :app:testDebugUnitTest` antes de abrir el PR.
- Compila y prueba dentro del contenedor Toolbox `etharyx-lsm-dev`. Ver [`docs/DEVELOPMENT.md`](docs/DEVELOPMENT.md).
- No instales herramientas desde Flatpak ni modifiques el sistema anfitrión para contribuir.

## Pruebas en dispositivo físico

- Las pruebas principales se hacen en un **teléfono Android físico**. El emulador es apoyo.
- Para cambios de interfaz, prueba con TalkBack activado y con el tamaño de fuente aumentado.
- Indica en el PR el modelo de dispositivo y la versión de Android usadas.

## Accesibilidad (obligatorio)

Todo cambio de interfaz debe cumplir:

- Compatibilidad con TalkBack y `contentDescription` en íconos e imágenes informativas.
- Objetivos táctiles de al menos 48dp.
- Contraste de color suficiente.
- Escalado de fuente sin pérdida de contenido.
- Ninguna información transmitida solo por audio; siempre con equivalente visual o textual.

## Seguridad y secretos

- **Nunca** subas claves, tokens, contraseñas, `google-services.json`, keystores ni `local.properties`.
- Si accidentalmente subes un secreto, avisa de inmediato al fundador y consulta [`SECURITY.md`](SECURITY.md).

## Revisión de PR

Un PR se aprueba cuando:

- [ ] Resuelve un *issue* o propuesta aprobada.
- [ ] Cumple las reglas de `AGENTS.md`.
- [ ] No contiene contenido lingüístico no validado ni material audiovisual sin autorización.
- [ ] Cumple los criterios de accesibilidad.
- [ ] No incluye secretos ni dependencias sin justificar.
- [ ] Mantiene la documentación sincronizada.

## Preguntas

¿Tienes dudas? Abre un *issue* con la etiqueta `pregunta`. No hay preguntas pequeñas.
