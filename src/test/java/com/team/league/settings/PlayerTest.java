package com.team.league.settings;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PlayerTest {

   private Player Werlyb;

   @BeforeEach
   public  void crearJugador(){
    Werlyb = new Player("GIANTS Werlyb", 0, Role.TOP, ExperienceLevel.MASTER, Shift.AFTERNOON);
   }

   @Test
   public void jugadorExiste(){
    assertNotNull(Werlyb);
   }

   @Test
   public void nicknameJugador(){
    assertEquals("GIANTS Werlyb", Werlyb.getNickname());
   }

   @Test
   public void eloJugador(){
    assertEquals(ExperienceLevel.MASTER, Werlyb.getExperienceLevel());
   }

}
