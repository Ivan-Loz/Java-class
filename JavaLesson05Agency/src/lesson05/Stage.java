package lesson05;

public class Stage {
 private Scary performer;

 public Stage(Scary performer) {
 this.performer = performer;
 }

 public void start() {
 performer.scare();
 }
}
