package Tasks;

public class Bilder extends Humann{
    private String Specialty;

    public Bilder(String name, String Specialty) {
        super(name);
        this.Specialty = Specialty;
        System.out.println("Конструктор Bilder: " + Specialty);
    }

    public void build() {
        System.out.println(getName() + " строит стройку " + Specialty);
    }
}
