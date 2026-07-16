package com.example.demoo.study0714.Hero;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class TwoCoin implements IGameService {
    private final Hero hero;


    @Override
    public void play() {
        System.out.println("game start");
        this.hero.attack();
        this.hero.ultime();
        System.out.println("end?");

        this.hero.attack();
        this.hero.ultime();
        System.out.println("game end");
    } //값이 채워지지 않으면 빨간줄


}
