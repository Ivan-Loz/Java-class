package lesson05;

public interface Scary {
 String DEFAULT_TITLE = "Вечер добрых ужасов";

 void scare();

 default void sayGoodbye() {
  System.out.println("Спасибо за внимание. Не забудьте испугаться!");
 }

 default void perform() {
  perform(DEFAULT_TITLE);
 }

 default void perform(String title) {
  if (!Scary.isValidTitle(title)) {
   title = DEFAULT_TITLE;
  }

  System.out.println("Номер: " + title);
  scare();
  sayGoodbye();
 }

 static boolean isValidTitle(String title) {
  return title != null && !title.isBlank();
 }
}
