package com.example.demoo.study0714.Hero;

import lombok.Getter;

public class AgilityHero extends BasicHero {

//    @Getter
//    private final String name;

    public AgilityHero(String name) {
        super(name);
    }

    @Override
    public void attack() {
        System.out.println("fast attack");
    }

    @Override
    public void ultime() {
        System.out.println("TTT");
    }

}
