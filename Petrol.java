package collections.four_dec_2026;

public class Petrol implements Fuel {

    private String name;

    public Petrol(String name) {
        this.name = name;
    }

    @Override
    public String fuelName() {
        return name;
    }

    @Override
    public String toString() {
        return fuelName();
    }
}