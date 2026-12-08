package collections.four_dec_2026;

public class Diesel implements Fuel {

    private String name;

    public Diesel(String name) {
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