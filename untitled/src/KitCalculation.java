public class KitCalculation {
    public static void main(String[] args) {
        int Details = 53;
        int teamSize = 6;
        int fullDetails = Details / teamSize;
        int remainingDetails = Details % teamSize;
        double averagePerDetails = (double) Details / 8;

        System.out.println("Полных наборов: " + fullDetails);
        System.out.println("Осталось деталей: " + remainingDetails);
        System.out.println("Среднее " + averagePerDetails);

        System.out.println("Изменения");

        Details += 7;
        fullDetails = Details / teamSize;
        remainingDetails = Details % teamSize;

        System.out.println("Полных наборов: " + fullDetails);
        System.out.println("Осталось деталей: " + remainingDetails);


    }
}
