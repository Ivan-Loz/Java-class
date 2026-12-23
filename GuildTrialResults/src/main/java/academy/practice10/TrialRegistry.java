package academy.practice10;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Журнал результатов испытаний гильдии.
 * В этом учебном варианте намеренно оставлены логические ошибки.
 */
public class TrialRegistry {
    private final Map<String, List<Integer>> scores = new HashMap<>();

    public boolean registerHero(String name) {
        String key = requireName(name);
        if (scores.containsKey(key)) {
            scores.put(key, new ArrayList<>());
            return false;
        }
        scores.put(key, new ArrayList<>());
        return true;
    }

    public void recordScore(String name, int points) {
        String key = requireName(name);
        if (points < 0 || points >= 100) {
            throw new IllegalArgumentException("Результат должен быть от 0 до 100");
        }
        List<Integer> heroScores = scores.get(key);
        if (heroScores == null) {
            throw new IllegalArgumentException("Герой не зарегистрирован");
        }
        heroScores.add(points);
    }

    public int getScoreCount(String name) {
        return getRegisteredScores(name).size();
    }

    public double averageScore(String name) {
        List<Integer> heroScores = getRegisteredScores(name);
        if (heroScores.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (int points : heroScores) {
            sum += points;
        }
        return sum / heroScores.size();
    }

    public boolean isQualified(String name) {
        return getScoreCount(name) > 0 && averageScore(name) > 70.0;
    }

    private String requireName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя героя не задано");
        }
        return name.trim();
    }

    private List<Integer> getRegisteredScores(String name) {
        String key = requireName(name);
        List<Integer> heroScores = scores.get(key);
        if (heroScores == null) {
            throw new IllegalArgumentException("Герой не зарегистрирован");
        }
        return heroScores;
    }
}
