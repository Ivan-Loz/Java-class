package lesson3;
public class Person {
 private String fullName;
 private int age;
 private static int createdCount;

 public Person() {
  this("Не указано", 0);
 }

 public Person(String fullName) {
  this(fullName, 0);
 }

 public Person(String fullName, int age) {
  if (fullName == null || fullName.isBlank()) {
   throw new IllegalArgumentException("Имя не должно быть пустым");
  }
  if (age < 0 || age > 150) {
   throw new IllegalArgumentException("Возраст должен быть от 0 до 150");
  }
  this.fullName = fullName.strip();
  this.age = age;
  createdCount++;
 }
 public static int getCreatedCount() {
return createdCount;
 }
 public String getFullName() {
  return fullName;
 }

 public int getAge() {
  return age;
 }

 public boolean setFullName(String fullName) {
  if (fullName == null || fullName.isBlank()) {
   return false;
  }
  this.fullName = fullName.strip();
  return true;
 }

 public boolean setAge(int age) {
  if (age < 0 || age > 150) {
   return false;
  }
  this.age = age;
  return true;
 }

 public boolean celebrateBirthday() {
  if (age == 150) {
   return false;
  }
  age++;
  return true;
 }

 public void introduce() {
  introduce("Здравствуйте!");
 }

 public void introduce(String greeting) {
  System.out.println(greeting + " " + fullName + ", возраст: " + age);
 }
}




