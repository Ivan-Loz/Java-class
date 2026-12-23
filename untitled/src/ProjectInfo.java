public class ProjectInfo {
    public static void main(String[] args) {
        //Стринг это массив чаров где лежит наш текст
        String projectName = "Каталог книг";
        String authorName = "Иваша";
        //Инт подходит для обычных чисел
        int bookCount = 120;
        //Дабл подходит для больших чисел и с числами с точкой
        double version = 1.5;
        //Булеан это логическая переменная 1 или 0 or true & false
        boolean published = false;
        //Константная переменная обозначает то что после её создания её значения не будет менятся
        final int MAX_BOOKS = 500;

        System.out.println("Проект: " + projectName);
        System.out.println("Имя: " + authorName);
        System.out.println("Счётчик книг: " + bookCount);
        System.out.println("Версия: " + version);
        System.out.println("Чтение: " + published);
        System.out.println("Всего книг: " + MAX_BOOKS);
    }
}
