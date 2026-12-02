
package academy.lesson10;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class HeroHealingTest {

    @Test
    void healingRestoresHealth() {
        Hero hero = new Hero("Артур", 100, 60, 500, 1);

        int restored = hero.heal(25);

        assertEquals(25, restored);
        assertEquals(85, hero.getHealth());
    }

    @Test
    void healingCannotExceedMaximum() {
        Hero hero = new Hero("Артур", 100, 60, 500, 1);

        int restored = hero.heal(80);

        assertEquals(40, restored);
        assertEquals(100, hero.getHealth());
    }

    @Test
    void zeroHealingIsRejected() {
        Hero hero = new Hero("Артур", 100, 60, 500, 1);

        assertThrows(IllegalArgumentException.class,
                () -> hero.heal(0));
    }
}
