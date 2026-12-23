package lesson05;

public class Vampire extends Monster implements FlyingScary  {
 public Vampire(String name) {
 super(name);
 }

 @Override
 public void makeSound() {
 System.out.println("Добрый вечер! Чеснок в заказ не добавляли?");
 }

 @Override
 public void scare() {
 System.out.println(getName() + " расправляет плащ.");
 makeSound();
 }

 @Override
 public void fly() {
 System.out.println(getName() + " летит доставлять пиццу.");
 }
}
