package com.team.league.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;
import java.util.Map;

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

    @Test
    void findPlayersByRoleTest(){
        // 1. Llamamos al método a través del servicio y guardamos el resultado en una Lista
        List<Player> midLaners = playerServiceTest.findPlayersByRole(Role.MID);

        // 2. Comprobamos que la lista no sea null y que tenga exactamente 1 jugador (Kerios)
        assertNotNull(midLaners);
        assertEquals(1, midLaners.size(), "Debería haber exactamente 1 jugador en el rol de MID");

        // 3. Comprobamos que el jugador que está dentro de la lista sea efectivamente Kerios
        assertEquals(Kerios, midLaners.get(0), "El jugador en la posición MID 0 debería ser Kerios");

        List<Player> junglers = playerServiceTest.findPlayersByRole(Role.JUNGLE);

        // 2. Comprobamos que la lista no sea null y que tenga exactamente 1 jugador (Kerios)
        assertNotNull(junglers);
        assertEquals(3, junglers.size(), "Debería haber exactamente 3 jugadores en el rol de JUNGLE");

        // 3. Comprobamos que el jugador que está dentro de la lista sea efectivamente Kerios
        assertEquals(ElMillor, junglers.get(2), "El jugador en la posición JUNGLA 2 debería ser ElMillor");


    }

    @Test
    void changePlayerExperienceLevelTest(){
        playerServiceTest.changePlayerExperienceLevel(Xokas, ExperienceLevel.BRONZE);
        assertEquals(ExperienceLevel.BRONZE, Xokas.getExperienceLevel());
    }

    @Test
    void getExperienceLevelStatisticsTest() {
        Map<String, Long> stats = playerServiceTest.getExperienceLevelStatistics();

        // Comprobamos que el mapa no sea null
        assertNotNull(stats);

        // Buscamos usando estrictamente Strings literales en mayúsculas
        // (Ajusta los números según los jugadores que metas en tu @BeforeEach)
        assertEquals(3L, stats.get("MASTER"));
    }
}
