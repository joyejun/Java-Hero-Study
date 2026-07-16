package com.example.demoo.study0714.Hero;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class GameService implements IGameService {
    private final Hero hero;

    @Override
    public final void play() {
        // final void play() 메서드 내부 로직의 제어권을 GameService 추상클래스가 갖는다
        // final void play() 메서드 내부 로직의 처음부터 끝까지 GameService 추상클래스가 만들어놓은대로만 호출하여 사용해야한다
        System.out.println(" --- Game Start --- ");
        int coinCount = getCoinCount();
        for (int i = 0; i < coinCount; i++) {
            if (i > 0) {
                System.out.println(" --- Game Continue? --- ");
            }
            each();
        }
        System.out.println(" --- Game End --- ");
    }

    private void each() {
        this.hero.attack();
        this.hero.ultime();
    }

    protected abstract int getCoinCount();
}
