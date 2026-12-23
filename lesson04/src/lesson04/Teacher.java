package lesson04;

public class Teacher extends Person {
 private String subject;

 public Teacher(String name, String subject) {
 super(name);
 this.subject = subject;
 }

 @Override
 public void introduce() {
 super.introduce();
 System.out.println("Я преподаю: " + subject);
 }
}