import java.util.Scanner;
abstract class Vehicle{
    String brand;
    String model;
    double rentalPricePerDay;

    Vehicle(String brand,String model,double rentalPricePerDay) {
        this.brand=brand;
        this.model=model;
        this.rentalPricePerDay=rentalPricePerDay;
    }
    abstract double calculateRentalCost(int days);
    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("rentalPricePerDay: " + rentalPricePerDay);
    }
}

class Car extends Vehicle {
    int seatingcapacity;

    Car(String brand,String model,double rentalpricePerDay, int seatingcapacity) {
        super(brand,model,rentalpricePerDay);
        this.seatingcapacity=seatingcapacity;
    }

    @Override
    double calculateRentalCost(int days){
        return rentalPricePerDay * days;
    }
    @Override 
    void displayDetails() {
        super.displayDetails();
        System.out.println("seating capacity : " + seatingcapacity);

    }
}
class Bike extends Vehicle {
    boolean helmetIncluded;

    Bike(String brand,String model, double rentalPricePerDay, boolean helmetIncluded) {
        super(brand,model,rentalPricePerDay);
        this.helmetIncluded = helmetIncluded;
    }
    @Override
    double calculateRentalCost(int days) {
        return rentalPricePerDay * days;
    }
    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("helmet included: " + helmetIncluded);
        
    }
}

public class vehicleRental {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- Car Details ---
        System.out.println("Enter Car Details:");
        System.out.print("Brand: ");
        String carBrand = sc.nextLine();
        System.out.print("Model: ");
        String carModel = sc.nextLine();
        System.out.print("Rental Price per Day: $");
        double carPrice = sc.nextDouble();
        System.out.print("Seating Capacity: ");
        int seating = sc.nextInt();
        System.out.print("Days to rent car: ");
        int carDays = sc.nextInt();

        Car car = new Car(carBrand, carModel, carPrice, seating);
        double carCost = car.calculateRentalCost(carDays);

        System.out.println("\n--- Car Details ---");
        car.displayDetails();
        System.out.println("Total Rental Cost: $" + carCost);

        sc.nextLine();

        // Bike Details
        System.out.println("\nEnter Bike Details:");
        System.out.print("Brand: ");
        String bikeBrand = sc.nextLine();
        System.out.print("Model: ");
        String bikeModel = sc.nextLine();
        System.out.print("Rental Price per Day: $");
        double bikePrice = sc.nextDouble();
        System.out.print("Helmet Included (true/false): ");
        boolean helmet = sc.nextBoolean();
        System.out.print("Days to rent bike: ");
        int bikeDays = sc.nextInt();

        Bike bike = new Bike(bikeBrand, bikeModel, bikePrice, helmet);
        double bikeCost = bike.calculateRentalCost(bikeDays);

        System.out.println("\n--- Bike Details ---");
        bike.displayDetails();
        System.out.println("Total Rental Cost: $" + bikeCost);

        sc.close();
    }
}