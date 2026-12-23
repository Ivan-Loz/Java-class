package zd3;
public class Main {
 public static void main(String[] args) {
 Scary ghost = new Pumpkin("Петя");
 ghost.perform("Хочет испугать кого-то");

 Scary printer = new Pumpkin("Коля");
 printer.perform();

 System.out.println("Проверка названия: " + Scary.isValidTitle("       "));
 System.out.println("Стандартное название: " + Scary.DEFAULT_TITLE);
 }
}
