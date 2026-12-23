public class PermissionDemo {
 public static void main(String[] args) {
 final int READ = 1; // 001
 final int WRITE = 2;// 010
 final int EXECUTE = 4; // 100

 int permissions = READ | WRITE;
 System.out.println("Чтение: " + ((permissions & READ) != 0));
 System.out.println("Запись: " + ((permissions & WRITE) != 0));

 permissions = permissions | EXECUTE;
 permissions = permissions & ~WRITE;

 System.out.println("Запись после изменения: " + ((permissions & WRITE) != 0));System.out.println("Выполнение: " + ((permissions & EXECUTE) != 0));
 }
}