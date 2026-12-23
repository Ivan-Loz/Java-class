package zd2;

public class OfficePrinter implements Scary {
 @Override
 public void scare() {
 System.out.println("Принтер: диплом не сохранён. Повторите попытку.");
 }
}