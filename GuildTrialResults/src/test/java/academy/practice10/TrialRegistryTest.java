package academy.practice10;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TrialRegistryTest {
    private TrialRegistry registry;

    @BeforeEach
    void setUp() {
        registry = new TrialRegistry();
    }

    @Test
    void newHeroCanBeRegistered() {
        boolean result = registry.registerHero("Артур");

        assertTrue(result);
        assertEquals(0, registry.getScoreCount("Артур"));
    }
}
