package com.team.league.settings;

public enum Role {
    TOP("TOP"),
    JUNGLE("JUNGLA"),
    MID("MEDIO"),
    ADC("ADC"),
    SUPPORT("SUPPORT");

    private final String roleText;

    Role (String roleText){
        this.roleText = roleText;
    }

    @Override
    public String toString(){
        return this.roleText;
    }
}
