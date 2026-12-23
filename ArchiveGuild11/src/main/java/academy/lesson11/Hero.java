package academy.lesson11;

import java.io.Serializable;

public class Hero implements Serializable {
 private static final long serialVersionUID = 1L;
 private final String name;
 private int level;
 private final int gold;
 private transient String sessionNote;

 public Hero(String name, int level, int gold) {
 if (name == null || name.isBlank()) {
 throw new IllegalArgumentException("Имя героя не может быть пустым");
 }
 if (level < 1 || gold < 0) {
 throw new IllegalArgumentException("Некорректный уровень или золото");
 }
 this.name = name;
 this.level = level;
 this.gold = gold;
 }

 public String getName() {
 return name;
 }

 public int getLevel() {
 return level;
 }

 public int getGold() {
 return gold;
 }
 public String getSessionNote() {
 return sessionNote;
 }

 public void setSessionNote(String sessionNote) {
 this.sessionNote = sessionNote;
 }
 public void levelUp(){
  level++;
 }

}