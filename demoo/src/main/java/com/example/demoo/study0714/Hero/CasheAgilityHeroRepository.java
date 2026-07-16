package com.example.demoo.study0714.Hero;

public class CasheAgilityHeroRepository extends CasheBasicHeroRepository<AgilityHero> {

    public CasheAgilityHeroRepository(AgilityHero[] heroes) {
        super(new AgilityHeroRepository(heroes));
    }
}
