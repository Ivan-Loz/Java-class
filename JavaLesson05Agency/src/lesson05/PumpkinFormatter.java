package lesson05;

public class PumpkinFormatter implements Poster.Formatter {
 @Override
 public String format(String text) {
 return "[ТЫКВА] " + text + " [ТЫКВА]";
 }
}
