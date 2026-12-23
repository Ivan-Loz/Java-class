package academy.lesson10;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class HeroDamageTest {

    @Test
    void hitReducesHealth() {
        Hero hero = new Hero("Артур", 100, 60, 500, 1);

        int damage = hero.receiveHit(30, 10);

        assertEquals(20, damage);
        assertEquals(40, hero.getHealth());
    }

    @Test
    void armorStopsWeakHit() {
        Hero hero = new Hero("Артур", 100, 60, 500, 1);

        int damage = hero.receiveHit(5, 20);

        assertEquals(0, damage);
        assertEquals(60, hero.getHealth());
    }

    @Test
    void negativeAttackIsRejected() {
        Hero hero = new Hero("Артур", 100, 60, 500, 1);

        assertThrows(IllegalArgumentException.class, () -> hero.receiveHit(-1, 10));
    }
    @Test
    void hitReducesHealthOne() {
        Hero hero = new Hero("Артур", 100, 60, 500, 1);

        int damage = hero.receiveHit(1000, 0);

        assertEquals(60, damage);
        assertEquals(0, hero.getHealth());
    }
}