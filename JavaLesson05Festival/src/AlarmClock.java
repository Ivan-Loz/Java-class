public class AlarmClock implements Scary{
    private String Name;
    public AlarmClock(String name) {
        this.Name = name;
    }
    public void makeSound() {
        System.out.println("Завтра понедельник. Первая пара в восемь");
    }

    @Override
    public void scare() {
        System.out.println(Name + " Звенит.");
        makeSound();
    }
    @Override
    public void sayGoodbye() {
        System.out.println("Зачем надо было меня бить?.");
    }
}
