package academy.lesson12;

import java.util.ArrayList;
import java.util.List;

/** Запускает задания в потоках и ожидает их окончания. */
public final class ExpeditionManager {
    private ExpeditionManager() {
    }

    public static void runOne(Expedition expedition) throws InterruptedException {
        if (expedition == null) {
            throw new IllegalArgumentException("Экспедиция не задана");
        }
        Thread worker = new Thread(expedition, "solo-" + expedition.getHeroName());
        worker.start();
        worker.join();
    }


    public static void runTwo(Expedition first, Expedition second) throws InterruptedException {
        throw new UnsupportedOperationException("Задание 1: реализовать runTwo");
    }

    public static int runGroup(List<Expedition> expeditions) throws InterruptedException {
        throw new UnsupportedOperationException("Задание 2: реализовать runGroup");
    }

    public static void runRounds(Expedition expedition, int rounds) throws InterruptedException {
        throw new UnsupportedOperationException("Задание 3: реализовать runRounds");
    }
}
