package com.team.league.service;

import java.util.List;

import com.team.league.settings.*;

public interface PlayerManagementService {

    public Player createPlayer(String nick, Integer id, Role role, ExperienceLevel elo, Shift shift);

    public Integer rosterSize();
    public void listRoster();
    public List<Player> findPlayersByRole(Role role);
    public void changePlayerExperienceLevel(Player player, ExperienceLevel elo);
}
