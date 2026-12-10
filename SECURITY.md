# Política de seguridad

## Versiones compatibles

ETHARYX LSM está en **fase fundacional**. Todavía no hay versiones publicadas. Cuando existan, esta sección indicará qué versiones reciben correcciones de seguridad.

## Reportar una vulnerabilidad

**No abras un *issue* público** para reportar vulnerabilidades, fugas de datos o secretos expuestos.

Repórtalo de forma privada mediante la función **"Report a vulnerability"** de GitHub (*private vulnerability reporting*) en el repositorio oficial del proyecto.

- **Canal:** reportes privados de GitHub.
- **Activación:** el canal estará disponible cuando el repositorio se publique en GitHub. Hasta entonces, no existe un canal público de reporte; si encuentras un problema de seguridad antes de esa fecha, comunícalo directamente al fundador por un medio privado.

Incluye, en la medida de lo posible:

- Descripción del problema y su impacto.
- Pasos para reproducirlo.
- Versión, commit o rama afectada.
- Propuesta de corrección, si la tienes.

## Qué esperar

1. **Acuse de recibo** en un plazo razonable.
2. **Evaluación** de la severidad y del alcance.
3. **Corrección** coordinada con quien reporta.
4. **Divulgación pública** una vez corregido el problema, con crédito a quien lo reportó si así lo desea.

## Secretos expuestos

Si detectas credenciales, claves API, `google-services.json`, keystores u otros secretos en el repositorio o en su historial:

1. Repórtalo de inmediato por el canal privado anterior.
2. **No intentes usar** el secreto para ningún fin.
3. El fundador revocará y rotará el secreto. Limpiar el historial de Git requiere una decisión explícita del fundador.

## Reglas de seguridad del proyecto

- No se incluyen secretos en el repositorio (ver [`AGENTS.md`](AGENTS.md)).
- No se activan servicios de pago sin autorización.
- Los datos de las personas usuarias se minimizan: se recopila solo lo necesario para la funcionalidad. *(Política de privacidad pendiente.)*
- Las dependencias deben provenir de fuentes oficiales y mantenerse actualizadas.

## Alcance

Esta política cubre el código y la infraestructura de ETHARYX LSM. No cubre servicios de terceros como GitHub, Google Play o Firebase; repórtalos a sus respectivos proveedores.
