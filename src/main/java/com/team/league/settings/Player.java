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

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Player other = (Player) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }
}
