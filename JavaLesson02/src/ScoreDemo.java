public class ScoreDemo {
 public static void main(String[] args) {
 int score = 75;

 if (score < 0 || score > 100) {
 System.out.println("Некорректный балл");
 } else if (score >= 90) {
 System.out.println("Отлично");
 } else if (score >= 75) {
 System.out.println("Хорошо");
 } else if (score >= 60) {
 System.out.println("Удовлетворительно");
 } else {
 System.out.println("Нужно повторить материал");
 }
 }
}