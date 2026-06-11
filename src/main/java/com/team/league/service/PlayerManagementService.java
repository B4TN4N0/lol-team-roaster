package com.team.league.service;

import com.team.league.settings.*;

public interface PlayerManagementService {

    public Player createPlayer(String nick, Integer id, Role role, ExperienceLevel elo, Shift shift);

    public Integer rosterSize();
    public void listRoster();
}
