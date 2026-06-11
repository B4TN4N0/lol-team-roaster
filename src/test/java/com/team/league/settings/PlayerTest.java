package com.team.league.settings;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PlayerTest {

   private Player Werlyb;

   @BeforeEach
   void crearJugador(){
      Werlyb = new Player("GIANTS Werlyb", 0, Role.TOP, ExperienceLevel.MASTER, Shift.AFTERNOON);

   }

   @Test
   void jugadorExiste(){
      assertNotNull(Werlyb);
   }

   @Test
   void nicknameJugador(){
      assertEquals("GIANTS Werlyb", Werlyb.getNickname());
   }

   @Test
   void eloJugador(){
    assertEquals(ExperienceLevel.MASTER, Werlyb.getExperienceLevel());
   }

}
