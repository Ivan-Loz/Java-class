public class MenuDemo {
 public static void main(String[] args) {
int command = 2;

 switch (command) {
 case 1:
 System.out.println("Создание записи");
 break;
 case 2:
 System.out.println("Просмотр записей");
 break;
case 3:
 System.out.println("Удаление записи");
 break;
 default:
 System.out.println("Неизвестная команда");
 break;
 }
 }
}