package academy.lesson10;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HeroStatusTest {

    @Test
    void IsTheheroAlive() {
        Hero hero = new Hero("Артур", 100, 60, 500, 1);
        //Проверка жив ли герой с 60хп
        boolean result = hero.isAlive();

        assertTrue(result);
        assertEquals(60, hero.getHealth());
    }
    @Test
    void IsTheheroAliveOne() {
        Hero hero = new Hero("Артур", 100, 60, 500, 1);

        //Проверка жив ли герой после удара на 1000 урона
        hero.receiveHit(1000, 0);
        boolean result = hero.isAlive();
        assertFalse(result);
        assertEquals(0, hero.getHealth());
    }
    @Test
    void IsTheheroAliveTwo() {
        Hero hero = new Hero("Артур", 100, 60, 500, 1);

        hero.receiveHit(1000, 0);

        //Проверка жив ли герой после хила в 10 хп (по условиям задание если хп героя 0 его можно вылечить)
        hero.heal(10);
        boolean result = hero.isAlive();
        assertTrue(result);
        assertEquals(10, hero.getHealth());
    }
}