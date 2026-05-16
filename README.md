# examenfinal-ayd2

## Code Smells en legacy

- Una sola clase mezcla validacion, formato, envio y auditoria.
- Uso de magic strings para tipos de notificacion.
- Acoplamiento directo con servicios concretos.
- Baja extensibilidad para nuevos canales y formatos.

## Patrones aplicados

- `Builder`: construye notificaciones de forma legible y valida obligatorios.
- `Strategy`: cada formato de notificacion se resuelve en una clase distinta.
- `Adapter`: SMS y Push se integran a una interfaz comun.
- `Facade`: centraliza el flujo de formateo, envio y auditoria.

## SOLID aplicado

- `SRP`: cada clase tiene una responsabilidad concreta.
- `OCP`: se pueden agregar nuevos formatos y canales sin modificar los existentes.
- `DIP`: la logica principal depende de abstracciones como `NotificationChannel`.
