package com.team.league.settings;

public class Player {

    private final String nickname;
    private Integer id;
    private Role role;
    private ExperienceLevel experienceLevel;
    private Shift shift;

    public Player(String nick, Integer id, Role role, ExperienceLevel elo, Shift shift){
        this.nickname = nick;
        this.id = id;
        this.role = role;
        this.experienceLevel = elo;
        this.shift = shift;
    }

    public void setShift(Shift shift){
        this.shift = shift;
    }

    public void setExperienceLevel(ExperienceLevel elo){
        this.experienceLevel = elo;
    }

    public void setRole(Role role){
        this.role = role;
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
