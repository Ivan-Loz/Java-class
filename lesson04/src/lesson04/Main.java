package lesson04;

public class Main {
 public static void main(String[] args) {
 Person[] people = {
 new Person("Олег"),
 new Student("Анна", "JAVA-31"),
 new Teacher("Ирина", "Java")
 };

 for (Person person : people) {
 welcome(person);
 System.out.println("---");
 }
 }

 public static void welcome(Person person) {
 person.introduce();
 }
}