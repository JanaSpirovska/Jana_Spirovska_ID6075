public class Main {
    public static void main(String[] args) {
    //Car car = new Car(7, 4);
    //car.startEngine();
    //car.openTrunk();
   // car.inflateWheel(3);
  //  car.openAllDoors();

    Car1 car1 = new Car1("Midel", 2025);
    Car1 car2 = new Car1("Midel", 2025);

    Car1 car3 = new Car1("Midel324224", 2025);

        System.out.println("Car1 == car 2" + (car1 == car2));
        System.out.println("Car1 == car 2" + (car1.equals(car2)));

        System.out.println("Car details: " + car1);
    }
}