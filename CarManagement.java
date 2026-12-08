
package collections.four_dec_2026;

import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class CarManagement {

    private List<Car> cars = Car.getList();

    private Scanner sc = new Scanner(System.in);

    // DEFAULT CARS
    public CarManagement() {

        cars.add(new Car(101, "Toyota", "Fortuner", 3500000,
                new Diesel("Diesel")));

        cars.add(new Car(102, "Hyundai", "Creta", 1500000,
                new Petrol("Petrol")));

        cars.add(new Car(103, "Tata", "Nexon", 1200000,
                new Cng("CNG")));

        cars.add(new Car(104, "Maruti", "Swift", 800000,
                new Petrol("Petrol")));

        cars.add(new Car(105, "Mahindra", "Thar", 1800000,
                new Diesel("Diesel")));
    }

    public void startApplication() {

        int choice;

        do {

            System.out.println("\n1. Add Car");
            System.out.println("2. Search Car");
            System.out.println("3. Delete Car");
            System.out.println("4. Update Car");
            System.out.println("5. Show All Cars");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    addCar();
                    break;

                case 2:
                    searchCar();
                    break;

                case 3:
                    deleteCar();
                    break;

                case 4:
                    updateCar();
                    break;

                case 5:
                    showAllCars();
                    break;

                case 6:
                    System.out.println("Application closed");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 6);

        sc.close();
    }

    // ADD CAR
    private void addCar() {

        Car newCar = new Car();

        newCar.acceptProperties(sc);

        if (newCar.getFuel() == null) {
            System.out.println("Fuel is null. Car not added");
            return;
        }

        for (Car car : cars) {

            if (car.getVehicleId() == newCar.getVehicleId()) {
                System.out.println("Vehicle ID already exists");
                return;
            }
        }

        cars.add(newCar);

        System.out.println("Car added successfully");
    }

    // SEARCH CAR
    private void searchCar() {

        System.out.println("Enter ID:");
        int searchId = Integer.parseInt(sc.nextLine());

        for (Car car : cars) {

            if (car.getVehicleId() == searchId) {
                System.out.println("Car found");
                car.showProperties();
                return;
            }
        }

        System.out.println("Car not found");
    }

    // DELETE CAR
    private void deleteCar() {

        System.out.println("Enter ID:");
        int deleteId = Integer.parseInt(sc.nextLine());

        for (Car car : cars) {

            if (car.getVehicleId() == deleteId) {

                cars.remove(car);

                System.out.println("Car deleted");
                return;
            }
        }

        System.out.println("Car not found");
    }

    // UPDATE CAR
    private void updateCar() {

        System.out.println("Enter ID:");
        int updateId = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < cars.size(); i++) {

            if (cars.get(i).getVehicleId() == updateId) {

                Car updatedCar = new Car();

                System.out.println("Enter updated details:");
                updatedCar.acceptProperties(sc);

                if (updatedCar.getFuel() == null) {
                    System.out.println("Invalid Fuel! Update Cancelled.");
                    return;
                }

                for (int j = 0; j < cars.size(); j++) {

                    if (i != j &&
                            cars.get(j).getVehicleId()
                                    == updatedCar.getVehicleId()) {

                        System.out.println("Vehicle ID already exists");
                        return;
                    }
                }

                cars.set(i, updatedCar);

                System.out.println("Car updated successfully");
                return;
            }
        }

        System.out.println("Car not found");
    }

    // SHOW ALL CARS - SORT BY PRICE
    private void showAllCars() {

        if (cars.isEmpty()) {
            System.out.println("No cars");
            return;
        }

        Collections.sort(cars);

        for (int i = 0; i < cars.size(); i++) {

            System.out.println("\nCar " + (i + 1));
            cars.get(i).showProperties();
        }
    }
}
