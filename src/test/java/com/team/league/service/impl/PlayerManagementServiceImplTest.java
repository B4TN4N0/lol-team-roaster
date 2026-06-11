package com.team.league.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.team.league.service.*;
import com.team.league.settings.*;

class PlayerManagementServiceImplTest {

    private PlayerManagementService playerServiceTest;
    private Player Werlyb;
    private Player Kerios;
    private Player Xokas;
    private Player Pochipoom;
    private Player ElMillor;

    @BeforeEach
    void setUp(){
        playerServiceTest = new PlayerManagementServiceImpl();
        Werlyb = playerServiceTest.createPlayer("GIANTS Werlyb", 0, Role.TOP, ExperienceLevel.MASTER, Shift.AFTERNOON);
        Kerios = playerServiceTest.createPlayer("Domador de Monos", 1, Role.MID, ExperienceLevel.GRANDMASTER, Shift.NIGHT);
        Xokas = playerServiceTest.createPlayer("Xokas_King", 2, Role.JUNGLE, ExperienceLevel.DIAMOND, Shift.AFTERNOON);
        Pochipoom = playerServiceTest.createPlayer("Me la Shaco", 3, Role.JUNGLE, ExperienceLevel.MASTER, Shift.MORNING);
        ElMillor = playerServiceTest.createPlayer("ElMillor", 4, Role.JUNGLE, ExperienceLevel.MASTER, Shift.NIGHT);
    }

    @Test
    void createPlayerTest(){
        assertNotNull(Werlyb);
        assertEquals("GIANTS Werlyb", Werlyb.getNickname());
        assertEquals(Role.TOP, Werlyb.getRole());
    }

    @Test
    void rosterSizeTest(){
        assertEquals(5, playerServiceTest.rosterSize());
    }

}
