package zd3;

public class Pumpkin implements Scary{
    private String Name;
    public Pumpkin(String name) {
        this.Name = name;
    }

    public void makeSound() {
        System.out.println("Тыква Кнопка: бу! Остальной текст съела мышь.");
    }

    @Override
    public void scare() {
        System.out.println(Name + " Вырастает.");
        makeSound();
    }
    @Override
    public void sayGoodbye() {
        System.out.println("Если было не страшно, представьте цены на конфеты..");
    }
}
