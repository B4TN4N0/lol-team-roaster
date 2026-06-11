# LoL Pro Team Roster Management System

![LoL Esports Team](./assets/crew.jpg)

## Contexto del Problema

El mánager general de un club profesional de League of Legends necesita un sistema para gestionar la plantilla de sus jugadores (`Player`). El sistema debe permitir asignar a los competidores a sus respectivos roles dentro de la Grieta del Invocador (`Role`) y obtener estadísticas de rendimiento y disponibilidad para las sesiones de entrenamiento (*Scrims*).

---

## Lógica de Negocio

1. **Roles de Juego:**
   Los roles disponibles en el equipo son:
   * `TOP` (Línea superior)
   * `JUNGLE` (Jungla)
   * `MID` (Línea central)
   * `ADC` (Tirador - Línea inferior)
   * `SUPPORT` (Soporte - Línea inferior)

2. **Información del Jugador:**
   Cada jugador (**`Player`**) cuenta con los siguientes datos:
   * Nombre / Nickname
   * Número de identificación (ID)
   * Rol asignado (`Role`)
   * Nivel de experiencia o rango de liga (`CHALLENGER`, `GRANDMASTER`, `MASTER`)
   * Turno de entrenamiento o *Scrim* (`MORNING`, `AFTERNOON`, `NIGHT`)

3. **Operaciones del Sistema:**
   * Asignar jugadores a sus roles correspondientes.
   * Cambiar el turno de entrenamiento de un jugador.
   * Buscar jugadores según su rol en el mapa.
   * Obtener estadísticas de la plantilla filtradas por su rango de liga.
   * Verificar si un rol específico tiene cubiertos todos los turnos de entrenamiento del día (`MORNING`, `AFTERNOON` y `NIGHT`).

---

## Historias de Usuario

1. **HU-1:** Crear jugadores en el sistema y asignarlos a sus roles de juego.
2. **HU-2:** Visualizar el número total de jugadores inscritos en la plantilla y listar su información detallada.
3. **HU-3:** Buscar jugadores pertenecientes a un rol específico.
4. **HU-4:** Actualizar el rango de liga (nivel de experiencia) de un jugador.
5. **HU-5:** Obtener estadísticas globales de la plantilla agrupadas por rango.
6. **HU-6:** Verificar la cobertura completa de turnos de entrenamiento por cada rol.

---

## Especificación de la Salida por Consola

```sh
=== LoL Pro Team Roster Management System ===

1. Creando jugadores y asignándolos a sus roles...

Miembro Faker asignado al rol MID
Miembro Elyoya asignado al rol JUNGLE
Miembro Hans Sama asignado al rol ADC
Miembro Hylissang asignado al rol SUPPORT

2. Jugadores creados en la plantilla:

Jugadores dados de alta: 4

Faker (ID: 1, Nivel: CHALLENGER, Turno: MORNING)
Elyoya (ID: 2, Nivel: GRANDMASTER, Turno: AFTERNOON)
Hans Sama (ID: 3, Nivel: GRANDMASTER, Turno: NIGHT)
Hylissang (ID: 4, Nivel: MASTER, Turno: MORNING)

3. Buscando jugadores por rol...

Jugadores en el rol de MID:
- Faker (ID: 1, Nivel: CHALLENGER, Turno: MORNING)

4. Actualización de rango (Experiencia)...

El jugador Elyoya cambió su nivel a CHALLENGER
Jugador: Elyoya (ID: 2, Nivel: CHALLENGER, Turno: AFTERNOON)

5. Estadísticas por rango de liga:

GRANDMASTER: 1 jugadores
CHALLENGER: 2 jugadores
MASTER: 1 jugadores

6. Verificando cobertura de turnos de entrenamiento por rol...

Rol TOP: Faltan turnos por cubrir
Rol JUNGLE: Faltan turnos por cubrir
Rol MID: Faltan turnos por cubrir
Rol ADC: Faltan turnos por cubrir
Rol SUPPORT: Faltan turnos por cubrir
