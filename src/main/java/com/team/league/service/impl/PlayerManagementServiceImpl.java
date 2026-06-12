package com.team.league.service.impl;

import java.util.ArrayList;
import java.util.List;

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
    public void changePlayerExperienceLevel(Player player, ExperienceLevel nuevoElo){
        player.setExperienceLevel(nuevoElo);
    }

}
