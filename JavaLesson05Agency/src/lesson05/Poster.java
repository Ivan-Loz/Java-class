package lesson05;

public class Poster {
 public interface Formatter {
 String format(String text);
 }

 public String prepare(String text, Formatter formatter) {
 return formatter.format(text);
 }
}
