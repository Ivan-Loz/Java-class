package lesson05;

public class Ghost extends Monster implements Scary {
 public Ghost(String name) {
 super(name);
 }

 @Override
 public void makeSound() {
 System.out.println("У-у-у! А пароль от Wi-Fi дадите?");
 }

 @Override
 public void scare() {
 System.out.println(getName() + " появляется из стены.");
 makeSound();
 }
 @Override
 public void sayGoodbye() {
 System.out.println("Извините, если напугал. Я вообще-то за Wi-Fi.");
 }
}