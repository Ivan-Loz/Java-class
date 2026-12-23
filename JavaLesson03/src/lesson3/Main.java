package lesson3;

public class Main {
 public static void main(String[] args) {
 Person person = new Person("Анна", 20);

 changeAge(person);
 System.out.println("После changeAge: " + person.getAge());

 replacePerson(person);
 System.out.println("После replacePerson: " + person.getFullName());
 System.out.println("Создано: " + Person.getCreatedCount());
 }

 public static void changeAge(Person value) {
 value.setAge(30);
 }

 public static void replacePerson(Person value) {
 value = new Person("Другой человек", 40);
 System.out.println("Внутри replacePerson: " + value.getFullName());
 }
}

