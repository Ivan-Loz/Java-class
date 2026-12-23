package sam;

public class Main {
    public static void main(String[] args) {

        City city = new City("Монако");
        City city1 = new City("Москва",8000000);

        System.out.println(city.GetName());
        System.out.println(city.GetPopulation());

        System.out.println(" ");

        System.out.println(city1.GetName());
        System.out.println(city1.GetPopulation());

        System.out.println(" ");

        System.out.println("Перегрузка isLarge(значение по умолчанию) :" +city1.isLarge());
        System.out.println("Перегрузка isLarge(значение 10млн) :"+city1.isLarge(10000000));

    }
}
