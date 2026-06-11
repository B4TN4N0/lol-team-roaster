package com.team.league;

import com.team.league.settings.Role;
import com.team.league.settings.Player;
import com.team.league.settings.ExperienceLevel;
import com.team.league.settings.Shift;
import com.team.league.service.PlayerManagementService;
import com.team.league.service.impl.PlayerManagementServiceImpl;

import java.util.List;
import java.util.Map;

public class App {
    public static void main(String[] args) {

        System.out.println("=== LoL Pro Team Roster Management System ===\n");

        // Inicializa el servicio de gestión de jugadores
        PlayerManagementService playerService = new PlayerManagementServiceImpl();

        /*
         * Historia de Usuario 1: Crear jugadores y asignarlos a sus roles
         * Crea los 5 roles indicados (TOP, JUNGLE, MID, ADC, SUPPORT)
         * Crea los 3 niveles de experiencia (CHALLENGER, GRANDMASTER, MASTER)
         * Crea los 3 turnos de entrenamiento (MORNING, AFTERNOON, NIGHT)
         * Crea los 4 jugadores indicados e incorpóralos a la plantilla
         */

        System.out.println("1. Creando jugadores y asignándolos a sus roles...\n");

        Player faker = playerService.createPlayer("Faker", 1, Role.MID,
                ExperienceLevel.CHALLENGER, Shift.MORNING);
        Player elyoya = playerService.createPlayer("Elyoya", 2, Role.JUNGLE,
                ExperienceLevel.GRANDMASTER, Shift.AFTERNOON);
        Player hansSama = playerService.createPlayer("Hans Sama", 3, Role.ADC,
                ExperienceLevel.GRANDMASTER, Shift.NIGHT);
        Player hyllissang = playerService.createPlayer("Hylissang", 4, Role.SUPPORT,
                ExperienceLevel.MASTER, Shift.MORNING);

      // Visualiza el número de jugadores en la plantilla
        System.out.println("\n2. Jugadores creados en la plantilla:\n");

        System.out.println("Jugadores dados de alta: %d\n".formatted(playerService.rosterSize()));

        /*
         * Muestra el listado de jugadores con su información
         */
        playerService.listRoster();
    }
}
        /*
         * Historia de Usuario 3: Buscar jugadores por Rol
/*         */
/*        System.out.println("\n3. Buscando jugadores por rol...\n");
/*        List<Player> midLaners = playerService.findPlayersByRole(Role.MID);
/*        System.out.println("Jugadores en el rol de MID:");
/*        midLaners.forEach(System.out::println);
/*
/*        /*
/*         * Historia de Usuario 4: Cambio de experiencia (Rango de Liga)
/*         * Cambia el nivel de Elo/experiencia de un jugador
/*         * Elyoya sube de GRANDMASTER a CHALLENGER
/*         */
/*        System.out.println("\n4. Actualización de rango (Experiencia)...\n");
/*        playerService.changePlayerExperienceLevel(elyoya, ExperienceLevel.CHALLENGER);
/*        System.out.println("El jugador " + elyoya.getName() + " cambió su nivel a " + elyoya.getExperienceLevel().name());
/*        System.out.println("Jugador: " + elyoya.toString());
/*
/*        /*
/*         * Historia de Usuario 5: Estadísticas por nivel de experiencia
/*         * getExperienceLevelStatistics() devuelve un mapa con el rango y la cantidad de jugadores
/*         */
/*        System.out.println("\n5. Estadísticas por rango de liga:\n");
/*        Map<String, Long> experienceStats = playerService.getExperienceLevelStatistics();
/*        experienceStats.forEach((level, count) ->
/*                System.out.println(level + ": " + count + " jugadores"));
/*
/*        /*
/*         * Historia de Usuario 6: Verificar cobertura de turnos de entrenamiento
/*         * Verifica si cada rol tiene cubiertos los 3 turnos de entrenamiento del día
/*         */
/*        System.out.println("\n6. Verificando cobertura de turnos de entrenamiento por rol...\n");
/*        for (Role role : Role.values()) {
/*            boolean isFullyCovered = playerService.isRoleFullyCovered(role);
/*            System.out.println("Rol " + role + ": " +
/*                    (isFullyCovered ? "Cubierto en todos los turnos" : "Faltan turnos por cubrir"));
/*        }
/*    }
/*}
/* */
