package com.example.demoo.study0714.Hero;

import lombok.Getter;


public interface Hero extends HeroAttack, HeroUltime {
    String getName();
//    public abstract String getName(String name);
}
