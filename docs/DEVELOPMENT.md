# Entorno de desarrollo

> **Estado:** documentado, pendiente de preparación. El fundador preparará el contenedor Toolbox desde la terminal de Fedora. Las herramientas listadas como "propuestas" aún no están instaladas y requieren autorización antes de instalarse.

## 1. Principio general

El desarrollo de ETHARYX LSM se realiza en un **contenedor Toolbox** sobre **Fedora 45 Silverblue**. Esto mantiene el sistema anfitrión limpio y reproducible.

- **No** se usa Flatpak para herramientas de desarrollo. OpenCode corre en Flatpak, pero no es una herramienta de compilación del proyecto.
- **No** se modifica el sistema anfitrión (`rpm-ostree`, capas o paquetes instalados en el host) sin autorización explícita.
- Las herramientas dentro del contenedor se instalan con `dnf` solo después de la autorización del fundador.

## 2. Entorno de referencia del anfitrión

| Recurso | Valor confirmado |
|---|---|
| Sistema | Fedora 45 Silverblue |
| RAM | 7.4 GiB |
| Swap | 7.4 GiB |
| Virtualización | KVM disponible |
| Git | 2.56.1 |
| Java en el host | No disponible en el PATH |
| ADB en el host | No disponible en el PATH |

Java y ADB **no** se instalan en el host. Se usarán dentro del contenedor.

## 3. Contenedor Toolbox

Nombre propuesto: `etharyx-lsm`.

Creación (la ejecuta el fundador desde la terminal del host):

```bash
toolbox create --release f45 --container etharyx-lsm
toolbox enter --container etharyx-lsm
```

Dentro de Toolbox, el directorio personal (`$HOME`) y el repositorio se comparten con el host. Por eso el repositorio puede editarse desde cualquier herramienta del host, mientras la compilación ocurre dentro del contenedor.

## 4. Herramientas propuestas dentro del contenedor

Ninguna de estas herramientas está instalada. Su instalación requiere autorización explícita (ver `ROADMAP.md`, D4).

| Herramienta | Propósito | Notas |
|---|---|---|
| `java-21-openjdk-devel` (JDK 21) | Compilar Kotlin y Gradle | JDK 17 también sirve como mínimo. Se recomienda 21. |
| Android SDK (command-line tools) | Plataforma, build-tools y platform-tools | Instalación en `~/Android/Sdk`, dentro del `$HOME` compartido |
| `android-tools` (ADB) | Comunicación con el teléfono físico | Ver sección 6 sobre permisos USB |
| `git` | Control de versiones | Ya disponible en el host (2.56.1) |
| Gradle | Compilación | **No se instala globalmente.** Se usa el Gradle Wrapper del proyecto |

Comando propuesto, a ejecutar dentro del contenedor y solo tras autorizar:

```bash
sudo dnf install java-21-openjdk-devel android-tools
```

## 5. Android Studio

**Decisión pendiente.** Android Studio no está resuelto para el entorno Toolbox:

- Instalarlo dentro del contenedor es posible, pero complicado (interfaz gráfica, emulador y KVM).
- Instalarlo desde Flatpak **no está permitido** por las reglas del proyecto para esta fase.
- Otra opción es instalarlo en el host, lo cual requiere autorización explícita por tratarse de una modificación del sistema anfitrión.

El fundador debe decidir la vía antes de la Misión 002-B. Mientras tanto, la compilación y las pruebas pueden hacerse desde la línea de comandos con el Gradle Wrapper.

## 6. Dispositivo físico y permisos

Las pruebas prioritarias se hacen en un teléfono Android físico (ver `ARCHITECTURE.md` §8). Antes de usarlo, verificar:

1. **Depuración USB** activada en el teléfono.
2. **Visibilidad desde el contenedor:** `adb devices` debe listar el teléfono dentro de Toolbox.
3. **Reglas udev:** en Fedora, el acceso USB de ADB puede requerir reglas `udev` en el host. Si `adb devices` no muestra el teléfono, este punto debe resolverse con autorización del fundador, ya que implica modificar el host.

## 7. Emulador (apoyo)

El emulador es apoyo, no la vía principal. Requiere:

- KVM disponible (`/dev/kvm`).
- Que el usuario pertenezca al grupo `kvm`. Verificar con `id` dentro del contenedor.

Se configurará solo si el fundador lo solicita.

## 8. Verificación del entorno

Lista de comprobación que el fundador puede ejecutar para confirmar el entorno. Ningún comando de esta lista modifica el sistema:

```bash
toolbox list
cat /etc/os-release
java -version
adb version
git --version
ls -l /dev/kvm
```

Dentro de Toolbox, los resultados de `java`, `adb` y `/dev/kvm` son los que importan para el proyecto. Los resultados del host no determinan el entorno de compilación.

## 9. Reglas del entorno

- No instalar paquetes ni herramientas sin autorización.
- No instalar nada desde Flatpak para el desarrollo.
- No modificar el host.
- No incluir rutas personales, claves de firma ni `local.properties` en el repositorio.
- Usar el Gradle Wrapper del proyecto. Versiones locales de Gradle no se consideran fuente de verdad.
