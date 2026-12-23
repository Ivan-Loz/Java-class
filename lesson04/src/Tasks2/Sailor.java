package Tasks2;

public class Sailor extends Human {
    private String ShipName;

    public Sailor(String name, String ShipName) {
        super(name);
        this.ShipName = ShipName;
    }

    @Override
    public void introduce() {
        super.introduce();
        System.out.println("Судно: " + ShipName);
    }
}
