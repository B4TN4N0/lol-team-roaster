package com.team.league.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.team.league.service.PlayerManagementService;
import com.team.league.settings.*;

public class PlayerManagementServiceImpl implements PlayerManagementService{

    private Map<Integer, Player> team = new HashMap<>();

    @Override
    public Player createPlayer(String nick, Integer id, Role role, ExperienceLevel elo, Shift shift){
        Player player = new Player (nick, id, role, elo, shift);
        team.put(id, player);

        System.out.println("Miembro " + nick + " asignado al rol " + role);

        return player;
    }

    @Override
    public Integer rosterSize(){
        return team.size();
    }

    @Override
    public void listRoster(){
        team.values().forEach(System.out::println);
    }

    @Override
    public List<Player> findPlayersByRole(Role role){
        List<Player> playersByRole = team.values().stream()
            .filter(player -> player.getRole() == role)
            .toList();
        return playersByRole;
    }

    @Override
    public void changePlayerExperienceLevel(Player player, ExperienceLevel nuevoElo) {

        Player jugadorDeLaLista = team.get(player.getId());

        if (jugadorDeLaLista != null) {
        jugadorDeLaLista.setExperienceLevel(nuevoElo);
        }
    }

    @Override
    public Map<String, Long> getExperienceLevelStatistics() {
        // 1. Agrupamos y contamos usando Streams
        return team.values().stream()
                .collect(Collectors.groupingBy(
                        player -> player.getExperienceLevel().toString(), // Criterio para agrupar
                        Collectors.counting()       // Qué queremos hacer: contar
                ));
    }

    @Override
    public Boolean isRoleFullyCovered(Role role) {
        // 1. Obtenemos todos los turnos únicos que tienen los jugadores de ese rol en la lista
        List<Shift> turnosCubiertos = team.values().stream()
                .filter(player -> player.getRole() == role) // Filtramos por el rol que nos piden
                .map(Player::getShift)                     // Nos quedamos solo con su turno (Shift)
                .distinct()                                // Eliminamos duplicados
                .toList();                                 // Lo pasamos a una lista

        // 2. Comprobamos si esa lista contiene los 3 turnos obligatorios del Enum Shift
        return turnosCubiertos.containsAll(List.of(Shift.MORNING, Shift.AFTERNOON, Shift.NIGHT));
    }
}
