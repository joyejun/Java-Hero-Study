package com.example.demoo.study0714.Hero;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class OneCoin implements IGameService {
    private final Hero hero;

    public void play() {
        System.out.println("game start");
        this.hero.attack();
        this.hero.ultime();
        System.out.println();
    } //값이 채워지지 않으면 빨간줄


}
