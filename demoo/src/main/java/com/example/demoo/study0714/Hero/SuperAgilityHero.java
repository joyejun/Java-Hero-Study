package com.example.demoo.study0714.Hero;

public class SuperAgilityHero extends AgilityHero {
    private final AgilityHero actual;

    //데코레이터 패턴
    public SuperAgilityHero(AgilityHero actual) {
        super(actual.getName());
        this.actual = actual;
    }

    @Override
    public void attack() {
        this.actual.attack();
        this.actual.attack();
    }

    @Override
    public void ultime() {
        this.actual.ultime();
        this.actual.ultime();
        this.actual.ultime();
    }

}
