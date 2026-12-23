package sam;

import java.io.Console;

public class City {
    private String name;
    private int population;
    private long LARGE_CITY_THRESHOLD = 1000000;

    public City() {
 this("Не указано", 0);
 }

 public City(String name) {
 this(name, 0);
 }

 public City(String name, int population) {
 if (name == null || name.isBlank()) {
 throw new IllegalArgumentException("Имя не должно быть пустым");
 }
 if (population < 0) {
 throw new IllegalArgumentException("Население не должно быть меньше нуля");
 }
 this.name = name.strip();
 this.population = population;
 }
 public String GetName(){
        return name;
 }
 public int GetPopulation(){
        return population;
 }


    boolean isLarge(){
        return isLarge(1000000);
    }
    boolean isLarge(int thereshold){
        return  population >= thereshold;
    }
    public static long totalPopulation(City[] cities) {
        long total = 0;
        for (City city : cities) {
            total += city.GetPopulation();
        }
        return total;
    }
}
