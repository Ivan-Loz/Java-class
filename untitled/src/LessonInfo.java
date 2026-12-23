public class LessonInfo {
 public static void main(String[] args) {
 String topic = "Введение в Java";
 int totalMinutes = 150;
 int breakMinutes = 10;
 boolean online = true;
 final int MINUTES_PER_HOUR = 60;

 System.out.println("Тема: " + topic);
 System.out.println("Продолжительность: " + totalMinutes);
 System.out.println("Перерыв: " + breakMinutes);
 System.out.println("Онлайн: " + online);
 System.out.println("Минут в часе: " + MINUTES_PER_HOUR);
}
}
