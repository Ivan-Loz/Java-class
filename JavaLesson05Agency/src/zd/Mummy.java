package zd;

import zd.Monster;
import zd.Scary;

public class Mummy extends Monster implements Scary {
    public Mummy(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println("Ш-ш-ш... Кто-нибудь видел конец бинта?");
    }

    @Override
    public void scare() {
        System.out.println(getName() + " Попытался напугать.");
        makeSound();
    }
}