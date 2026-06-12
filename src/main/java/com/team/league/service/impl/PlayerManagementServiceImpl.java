package com.team.league.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.team.league.service.PlayerManagementService;
import com.team.league.settings.*;

public class PlayerManagementServiceImpl implements PlayerManagementService{

    private final List<Player> team = new ArrayList<Player>();

    @Override
    public Player createPlayer(String nick, Integer id, Role role, ExperienceLevel elo, Shift shift){
        Player player = new Player (nick, id, role, elo, shift);
        team.add(player);

        System.out.println("Miembro " + nick + " asignado al rol " + role);

        return player;
    }

    @Override
    public Integer rosterSize(){
        return team.size();
    }

    @Override
    public void listRoster(){
        team.forEach(System.out::println);
    }

    @Override
    public List<Player> findPlayersByRole(Role role){
        List<Player> playersByRole = team.stream()
            .filter(player -> player.getRole() == role)
            .toList();
        return playersByRole;
    }

    @Override
    public void changePlayerExperienceLevel(Player player, ExperienceLevel nuevoElo) {
        // 1. Buscamos la posición del jugador en la lista usando el equals por ID
        int index = team.indexOf(player);

        if (index != -1) {
            // 2. Recuperamos el objeto EXACTO que está guardado en la lista
            Player jugadorDeLaLista = team.get(index);

            // 3. Modificamos su Elo directamente en la lista usando su setter
            jugadorDeLaLista.setExperienceLevel(nuevoElo);
        }
    }

    @Override
    public Map<String, Long> getExperienceLevelStatistics() {
        // 1. Agrupamos y contamos usando Streams
        return team.stream()
                .collect(Collectors.groupingBy(
                        player -> player.getExperienceLevel().toString(), // Criterio para agrupar
                        Collectors.counting()       // Qué queremos hacer: contar
                ));
    }

    @Override
    public Boolean isRoleFullyCovered(Role role) {
        // 1. Obtenemos todos los turnos únicos que tienen los jugadores de ese rol en la lista
        List<Shift> turnosCubiertos = team.stream()
                .filter(player -> player.getRole() == role) // Filtramos por el rol que nos piden
                .map(Player::getShift)                     // Nos quedamos solo con su turno (Shift)
                .distinct()                                // Eliminamos duplicados
                .toList();                                 // Lo pasamos a una lista

        // 2. Comprobamos si esa lista contiene los 3 turnos obligatorios del Enum Shift
        return turnosCubiertos.containsAll(List.of(Shift.MORNING, Shift.AFTERNOON, Shift.NIGHT));
    }
}
