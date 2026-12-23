package academy.lesson11;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Guild implements Serializable {
 private static final long serialVersionUID = 1L;
 private final String title;
 private final ArrayList<Hero> heroes = new ArrayList<>();

 public Guild(String title) {
 if (title == null || title.isBlank()) {
 throw new IllegalArgumentException("Название гильдии не может быть пустым");
 }
this.title = title;
 }

 public String getTitle() {
 return title;
 }

 public void addHero(Hero hero) {
 if (hero == null) {
 throw new IllegalArgumentException("Нельзя добавить null вместо героя");
 }
 heroes.add(hero);
 }

 public int countHeroes() {
 return heroes.size();
 }

 public List<Hero> getHeroes() {
 return List.copyOf(heroes);
 }
}
