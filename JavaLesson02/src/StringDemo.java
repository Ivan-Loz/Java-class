public class StringDemo {
 public static void main(String[] args) {
 String language = "Java";
 String other = new String("Java");

 System.out.println(language == other); // false
 System.out.println(language.equals(other)); // true
 System.out.println(language.length()); // 4
 System.out.println(language.charAt(0)); // J
 System.out.println(language.substring(1, 3)); // av
 System.out.println(language.contains("va")); // true
 }
}