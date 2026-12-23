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
        if (first == null && second == null) {
            throw new IllegalArgumentException("Экспедиция не задана");
        }
        Thread worker = new Thread(first, "pair-" + first.getHeroName());
        Thread workerOne = new Thread(second, "pair-" + second.getHeroName());
        worker.start();
        workerOne.start();
        worker.join();
        workerOne.join();
    }

    public static int runGroup(List<Expedition> expeditions) throws InterruptedException {
        int summa = 0;
        if (expeditions == null) {
            throw new IllegalArgumentException("Экспедиция не задана");
        }
        List<Thread> workers = new ArrayList<>();
        for(Expedition exp : expeditions){
            workers.add(new Thread(exp, "group-"+ exp.getHeroName()));
        }
        for (Thread worker : workers) {
            worker.start();
        }
        for (Thread worker : workers) {
            worker.join();
        }
        for (Expedition exp : expeditions){
            summa += exp.getCompletedStages();
        }
        return summa;
    }

    public static void runRounds(Expedition expedition, int rounds) throws InterruptedException {
        if (expedition == null || rounds <=0) {
            throw new IllegalArgumentException("Экспедиция не задана");
        }
        for(int i =0 ;i < rounds;i++){
            Thread worker = new Thread(expedition, "round-" +rounds + "-" + expedition.getHeroName());
            worker.start();
            worker.join();
        }
    }
}
