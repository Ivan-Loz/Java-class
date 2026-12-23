package Tasks;

public class Humann {
    private String name;

    public Humann(String name) {
        this.name = name;
        System.out.println("Конструктор Humann: " + name);
    }

    public String getName() {
        return name;
    }
}
