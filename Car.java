
package collections.four_dec_2026;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Car extends Vehicle implements Comparable<Car> {

    private double price;
    private Fuel fuel;

    private static List<Car> list = new ArrayList<>();

    Car() {

    }

    public Car(int vehicleId, String brand, String model,
               double price, Fuel fuel) {

        super(vehicleId, brand, model);
        this.price = price;
        this.fuel = fuel;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Fuel getFuel() {
        return fuel;
    }

    public void setFuel(Fuel fuel) {
        this.fuel = fuel;
    }

    public static List<Car> getList() {
        return list;
    }

    @Override
    public int compareTo(Car car) {
        return Double.compare(this.price, car.price);
    }

    @Override
    public void acceptProperties(Scanner sc) {

        System.out.println("Enter Vehicle ID: ");
        setVehicleId(Integer.parseInt(sc.nextLine()));

        System.out.println("Enter Vehicle Brand: ");
        setBrand(sc.nextLine());

        System.out.println("Enter Vehicle Model: ");
        setModel(sc.nextLine());

        System.out.println("Enter Vehicle Price: ");
        setPrice(Double.parseDouble(sc.nextLine()));

        System.out.println("Select Fuel");
        System.out.println("1. Petrol");
        System.out.println("2. Diesel");
        System.out.println("3. CNG");

        System.out.println("Enter the Choice:");
        int choice = Integer.parseInt(sc.nextLine());

        switch (choice) {

            case 1:
                setFuel(new Petrol("Petrol"));
                break;

            case 2:
                setFuel(new Diesel("Diesel"));
                break;

            case 3:
                setFuel(new Cng("CNG"));
                break;

            default:
                System.out.println("Invalid Fuel Choice!");
                setFuel(null);
        }
    }

    @Override
    public void showProperties() {

        System.out.println("Vehicle ID: " + getVehicleId());
        System.out.println("Brand: " + getBrand());
        System.out.println("Model: " + getModel());
        System.out.println("Price: " + getPrice());
        System.out.println("Fuel Type: " + getFuel());
    }

    @Override
    public String toString() {

        return "\nVehicle ID: " + getVehicleId()
                + "\nBrand: " + getBrand()
                + "\nModel: " + getModel()
                + "\nPrice: " + getPrice()
                + "\nFuel: " + getFuel();
    }
}
