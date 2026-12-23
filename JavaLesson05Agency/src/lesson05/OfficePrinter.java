package lesson05;

public class OfficePrinter implements Scary {
 @Override
 public void scare() {
 System.out.println("Принтер: диплом не сохранён. Повторите попытку.");
 }
}