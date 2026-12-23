package academy.lesson12;

/** Одна задача-экспедиция. Каждый объект выполняется одним потоком за раз. */
public final class Expedition implements Runnable {
    private final String heroName;
    private final int stagesPerTrip;
    private int completedStages;
    private int trips;
    private String lastThreadName;

    public Expedition(String heroName, int stagesPerTrip) {
        if (heroName == null || heroName.isBlank()) {
            throw new IllegalArgumentException("Имя героя не должно быть пустым");
        }
        if (stagesPerTrip <= 0) {
            throw new IllegalArgumentException("Число этапов должно быть положительным");
        }
        this.heroName = heroName;
        this.stagesPerTrip = stagesPerTrip;
    }

    @Override
    public void run() {
        lastThreadName = Thread.currentThread().getName();
        for (int stage = 1; stage <= stagesPerTrip; stage++) {
            completedStages++;
        }
        trips++;
    }


    public String getHeroName() {
        return heroName;
    }

    public int getStagesPerTrip() {
        return stagesPerTrip;
    }

    public int getCompletedStages() {
        return completedStages;
    }

    public int getTrips() {
        return trips;
    }

    public String getLastThreadName() {
        return lastThreadName;
    }
}
