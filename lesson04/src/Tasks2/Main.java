package Tasks2;

public class Main {
    public static void main(String[] args) {
        Human human = new Human("Олег");
        Sailor sailor = new Sailor("Дима", "чайник");

        human.introduce();
        sailor.introduce();
    }
}
