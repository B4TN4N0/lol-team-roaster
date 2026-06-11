package com.team.league.settings;

public class Player {

    private final String nickname;
    private Integer id;
    private String role;
    private String experienceLevel;
    private String shift;

    Player(String nick, Integer id, String role, String elo, String shift){
        this.nickname = nick;
        this.id = id;
        this.role = role;
        this.experienceLevel = elo;
        this.shift = shift;
    }

    public void setShift(String shift){
        this.shift = shift;
    }

    public void setExperienceLevel(String elo){
        this.experienceLevel = elo;
    }

    public void setRole(String role){
        this.role = role;
    }

    public String getNickname(){
        return this.nickname;
    }

    public Integer getId(){
        return this.id;
    }

    public String getRole(){
        return this.role;
    }

    public String getExperienceLevel(){
        return this.experienceLevel;
    }

    public String getShift(){
        return this.shift;
    }

    @Override
    public String toString(){
        return ("(ID: " + id + ", Jugador: " + nickname + ", Posición: " + role +", Nivel; " + experienceLevel + ", Entrenamiento: " + shift +")");
    }
}
