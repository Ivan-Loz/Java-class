package Tasks;

import lesson04.Student;

public class Main {
    public static void main(String[] args) {
        Bilder bilder = new Bilder("Анна", "Укладывает плитку");
        System.out.println("Объект создан");
        System.out.println("Имя: " + bilder.getName());
        bilder.build();
    }
}
