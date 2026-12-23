package academy.lesson10;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HeroPurchaseTest {
    private Hero hero;

    @BeforeEach
    void setUp() {
        hero = new Hero("Артур", 100, 60, 500, 1);
    }

    @Test
    void successfulPurchaseChangesCoinsAndPotions() {
        boolean result = hero.buyPotion(80, 2);

        assertTrue(result);
        assertEquals(340, hero.getCoins());
        assertEquals(3, hero.getPotions());
    }

    @Test
    void insufficientCoinsDoNotChangeState() {
        boolean result = hero.buyPotion(300, 2);

        assertFalse(result);
        assertEquals(500, hero.getCoins());
        assertEquals(1, hero.getPotions());
    }

    @Test
    void zeroQuantityIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> hero.buyPotion(80, 0));
    }

    @Test
    void largePurchaseDoesNotOverflowCost() {
        boolean result = hero.buyPotion(Integer.MAX_VALUE, 2);

        assertFalse(result);
        assertEquals(500, hero.getCoins());
        assertEquals(1, hero.getPotions());
    }
    @Test
    void PurchasingMultiplePotionsInASingleTransaction() {
        //Тест1
        boolean result = hero.buyPotion(100, 2);

        assertTrue(result);
        assertEquals(300, hero.getCoins());
        assertEquals(3, hero.getPotions());

        //Тест 2
        result = hero.buyPotion(100, 3);

        assertTrue(result);
        assertEquals(0, hero.getCoins());
        assertEquals(6, hero.getPotions());

        //Тест 3
        result = hero.buyPotion(100, 1);

        assertFalse(result);


    }
}
