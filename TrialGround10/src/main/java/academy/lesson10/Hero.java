package academy.lesson10;

public class Hero {
    private final String name;
    private final int maxHealth;
    private int health;
    private int coins;
    private int potions;

    public Hero(String name, int maxHealth, int health, int coins, int potions) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя героя не задано");
        }
        if (maxHealth <= 0 || health < 0 || health > maxHealth
                || coins < 0 || potions < 0) {
            throw new IllegalArgumentException("Некорректные данные героя");
        }
        this.name = name;
        this.maxHealth = maxHealth;
        this.health = health;
        this.coins = coins;
        this.potions = potions;
    }

    public String getName() {
        return name;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getHealth() {
        return health;
    }

    public int getCoins() {
        return coins;
    }

    public int getPotions() {
        return potions;
    }

    public int receiveHit(int attack, int armor) {
        // return attack - armor; // Учебная ошибка: здоровье не меняется.

        if (attack < 0 || armor < 0) {
            throw new IllegalArgumentException("Атака и защита не могут быть отрицательными");
        }
        int damage = Math.max(0, attack - armor);
        int actualDamage = Math.min(damage,health);
        health -= actualDamage;
        return actualDamage;
    }

    public int heal(int points) {
        if (points <= 0) {
            throw new IllegalArgumentException("Лечение должно быть положительным");
        }
        int restored = Math.min(points, maxHealth - health);
        health += restored;
        return restored;
    }

    public boolean buyPotion(int price, int quantity) {
 if (price <= 0 || quantity <= 0) {
 throw new IllegalArgumentException("Цена и количество должны быть положительными");
 }
 long total = (long) price * quantity;
 if (total > coins) {
 return false;
 }
 if ((long) potions + quantity > Integer.MAX_VALUE) {
 throw new IllegalArgumentException("Слишком много зелий");
 }
 coins -= (int) total;
 potions += quantity;
 return true;
 }
    public boolean isAlive(){
        return health > 0;
    }
}

