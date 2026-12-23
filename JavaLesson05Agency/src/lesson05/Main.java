package lesson05;

public class Main {
 public static void main(String[] args) {
 Poster.Formatter formatter = new PumpkinFormatter();
 Poster poster = new Poster();

 String result = poster.prepare("Привидения ищут Wi-Fi", formatter);
System.out.println(result);
 }
}
