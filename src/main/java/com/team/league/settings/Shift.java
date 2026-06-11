package com.team.league.settings;

public enum Shift {
    MORNING("MAÑANA"),
    AFTERNOON("TARDE"),
    NIGHT("NOCHE");

    private final String shift;

    Shift (String shift){
        this.shift = shift;
    }

    @Override
    public String toString(){
        return this.shift;
    }
}
