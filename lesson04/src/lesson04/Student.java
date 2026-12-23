package lesson04;

public class Student extends Person {
 private String groupName;

 public Student(String name, String groupName) {
 super(name);
 this.groupName = groupName;
 }

 @Override
 public void introduce() {
 super.introduce();
 System.out.println("Моя группа: " + groupName);
 }

 public void study() {
 System.out.println(getName() + " выполняет учебное задание");
 }
}

