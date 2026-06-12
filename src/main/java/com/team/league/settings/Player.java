package com.team.league.settings;

public class Player {

    private final String nickname;
    private final Integer id;
    private final Role role;
    private ExperienceLevel experienceLevel;
    private final Shift shift;

    public Player(String nick, Integer id, Role role, ExperienceLevel elo, Shift shift){
        this.nickname = nick;
        this.id = id;
        this.role = role;
        this.experienceLevel = elo;
        this.shift = shift;
    }

    public void setExperienceLevel(ExperienceLevel elo){
        this.experienceLevel = elo;
    }

    public String getNickname(){
        return this.nickname;
    }

    public Integer getId(){
        return this.id;
    }

    public Role getRole(){
        return this.role;
    }

    public ExperienceLevel getExperienceLevel(){
        return this.experienceLevel;
    }

    public Shift getShift(){
        return this.shift;
    }

    @Override
    public String toString(){
        return ("(ID: " + id + ", Jugador: " + nickname + ", Posición: " + role +", Nivel; " + experienceLevel + ", Entrenamiento: " + shift +")");
    }
}
