package com.example.demoo.study0714.Hero;

public class ThreeCoin extends GameService {
    public ThreeCoin(Hero hero) {
        super(hero);
    }

    @Override
    protected int getCoinCount() {
        return 3;
    }
}
