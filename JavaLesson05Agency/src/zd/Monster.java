package zd;

public abstract class Monster {
    private String name;

    public Monster(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void introduce() {
        System.out.println("Меня зовут " + name);
    }

    public abstract void makeSound();
}