package academy.lesson12;

import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ExpeditionTest {
    @Test
    void constructorRejectsInvalidValues() {
        assertThrows(IllegalArgumentException.class, () -> new Expedition(" ", 3));
        assertThrows(IllegalArgumentException.class, () -> new Expedition("Мира", 0));
    }

    @Test
    void runPerformsOneTripInTheCurrentThread() {
        Expedition expedition = new Expedition("Мира", 3);
        String currentThread = Thread.currentThread().getName();
        expedition.run();
        assertEquals(3, expedition.getCompletedStages());
        assertEquals(1, expedition.getTrips());
        assertEquals(currentThread, expedition.getLastThreadName());
    }

    @Test
    void anotherDirectRunAccumulatesProgress() {
        Expedition expedition = new Expedition("Мира", 3);
        expedition.run();
        expedition.run();
        assertEquals(6, expedition.getCompletedStages());
        assertEquals(2, expedition.getTrips());
    }

    @Test
    void soloLaunchWaitsForTheResult() throws InterruptedException {
        Expedition expedition = new Expedition("Мира", 4);
        ExpeditionManager.runOne(expedition);
        assertEquals(4, expedition.getCompletedStages());
        assertEquals(1, expedition.getTrips());
        assertEquals("solo-Мира", expedition.getLastThreadName());
    }

    @Test
    void soloLaunchRejectsNull() {
        assertThrows(IllegalArgumentException.class, () -> ExpeditionManager.runOne(null));
    }

    @Test
    void twoHeroesWorkInTwoDifferentThreads() throws InterruptedException {
        Expedition mira = new Expedition("Мира", 3);
        Expedition bor = new Expedition("Бор", 5);
        ExpeditionManager.runTwo(mira, bor);
        assertEquals(3, mira.getCompletedStages());
        assertEquals(5, bor.getCompletedStages());
        assertEquals("pair-Мира", mira.getLastThreadName());
        assertEquals("pair-Бор", bor.getLastThreadName());
        assertNotEquals(mira.getLastThreadName(), bor.getLastThreadName());
    }

    @Test
    void groupWaitsForEveryoneAndReturnsTotal() throws InterruptedException {
        Expedition mira = new Expedition("Мира", 2);
        Expedition bor = new Expedition("Бор", 4);
        Expedition ada = new Expedition("Ада", 3);
        int total = ExpeditionManager.runGroup(List.of(mira, bor, ada));
        assertEquals(9, total);
        assertEquals(1, mira.getTrips());
        assertEquals(1, bor.getTrips());
        assertEquals(1, ada.getTrips());
        assertEquals("group-Ада", ada.getLastThreadName());
    }

    @Test
    void emptyGroupDoesNotCreateAnyWorkers() throws InterruptedException {
        assertEquals(0, ExpeditionManager.runGroup(List.of()));
    }

    @Test
    void repeatedTripsCreateFreshThreads() throws InterruptedException {
        Expedition mira = new Expedition("Мира", 2);
        ExpeditionManager.runRounds(mira, 3);
        assertEquals(6, mira.getCompletedStages());
        assertEquals(3, mira.getTrips());
        assertEquals("round-3-Мира", mira.getLastThreadName());
    }

    @Test
    void zeroRoundsAreRejected() {
        Expedition mira = new Expedition("Мира", 2);
        assertThrows(IllegalArgumentException.class, () -> ExpeditionManager.runRounds(mira, 0));
        assertEquals(0, mira.getTrips());
    }
}
