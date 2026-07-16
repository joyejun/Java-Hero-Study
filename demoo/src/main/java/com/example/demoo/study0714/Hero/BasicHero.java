package com.example.demoo.study0714.Hero;

import lombok.Getter;

public abstract class BasicHero implements Hero {
    // 공통 메서드
    private String name; // 공통 필드

    public BasicHero(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return this.name;
    }

}

