class Car {

    // Attributes
    String make;
    String model;
    int year;

    // Method to display car details
    void displayDetails() {
        System.out.println("Car Make  : " + make);
        System.out.println("Car Model : " + model);
        System.out.println("Car Year  : " + year);
        System.out.println();
    }

    public static void main(String[] args) {

        // Creating first object
        Car car1 = new Car();
        car1.make = "Toyota";
        car1.model = "Forturner";
        car1.year = 2022;

        // Creating second object
        Car car2 = new Car();
        car2.make = "Honda";
        car2.model = "Civic";
        car2.year = 2021;

        // Calling method
        car1.displayDetails();
        car2.displayDetails();
    }
}
