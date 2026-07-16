package com.example.demoo.study0714.Hero;

import lombok.Getter;

public class StrengthHero extends BasicHero {

//    @Getter
//    private final String name;

    public StrengthHero(String name) {
        super(name);
    }

    @Override
    public void attack() {
        System.out.println("attack");
    }

    @Override
    public void ultime() {
        System.out.println("AAA");
    }
}
