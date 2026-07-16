package com.example.demoo.study0714.Hero;

// 에러 해결을 위한 단축키 : 빨간밑줄 혹은 노란밑줄에 키보드 커서를 두고 Option + Enter -> 해결책을 리스트로 보여줌
public class StrengthHeroRepository extends BasicHeroRepository<StrengthHero> {
    public StrengthHeroRepository(StrengthHero[] heroes) {
        super(heroes);
    }
}
