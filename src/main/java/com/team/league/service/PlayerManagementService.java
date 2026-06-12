package com.team.league.service;

import java.util.List;
import java.util.Map;

import com.team.league.settings.*;

public interface PlayerManagementService {
    /*LAS INTERFACES SON PUBLICAS Y ABSTRACTAS POR DEFECTO*/
    Player createPlayer(String nick, Integer id, Role role, ExperienceLevel elo, Shift shift);
    Integer rosterSize();
    void listRoster();
    List<Player> findPlayersByRole(Role role);
    void changePlayerExperienceLevel(Player player, ExperienceLevel elo);
    Map<String, Long> getExperienceLevelStatistics();
    Boolean isRoleFullyCovered(Role role);
}
