package com.example.demoo.study0714.Hero;

public final class DemoApp {
    public static void main(String[] args) {

//        CrudRepository<AgilityHero> casheRepository = new AgilityHeroRepository(
//                new AgilityHero[]{
//                        new AgilityHero("Slark"),
//                        new AgilityHero("Night Stalker"), // 문제 (1) 힘 영웅임에도 생성자에 함께 Hero[] 인터페이스 다형성 배열로 주입 가능
//                        new AgilityHero("Drow Ranger"),
//                }
//        );
        AgilityHero slark = new AgilityHero("Slark");
        CrudRepository<AgilityHero> casheRepository = new CasheAgilityHeroRepository(
                new AgilityHero[]{
                        new SuperAgilityHero(slark),
                        new AgilityHero("drow Ranger"),
                }
        );


//        casheRepository.create(new StrengthHero("Slarkkkk")); // 문제 (2) 힘 영웅임에도 create 메서드에 Hero 인터페이스 다형성으로 주입 가능
//        casheRepository.create(new AgilityHero("night"));
//        casheRepository.delete("Slark");
//        casheRepository.create(new AgilityHero("midnight"));

        casheRepository.findByName("Slark");
        casheRepository.findByName("Slark");
        casheRepository.findByName("HD");
        Hero selectedHero = casheRepository.findByName("Slark");

        IGameService gameService = new ThreeCoin(selectedHero);
        gameService.play();

    }
}
