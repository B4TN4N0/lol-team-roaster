package com.team.league.service.impl;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.team.league.service.*;
import com.team.league.settings.*;

public class PlayerManagementServiceImplTest {

    PlayerManagementService playerServiceTest = new PlayerManagementServiceImpl();
    @Test
    public void createPlayerTest(){
        Player Werlyb = playerServiceTest.createPlayer("GIANTS Werlyb", 0, Role.TOP, ExperienceLevel.MASTER, Shift.AFTERNOON);
    }

}
