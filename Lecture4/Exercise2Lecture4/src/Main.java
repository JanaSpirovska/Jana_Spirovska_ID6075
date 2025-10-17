public class Main {
    public static void main(String[] args) {
        //Car car1 = new Car("Minivan", 8, "Petrol", "white");
        //Car car2 = new Car();

        //car2.setNoSeats(6);
        //car2.setColour("pink");


        //car1.printCar();
        //car2.printCar();

        Car[] cars = new Car[5];
        cars[0] = new Car();
        cars[1] = new Car("Coupe", 5, "Diesel", "black");
        cars[2] = new Car("Chevrolet", 6, "Petrol","blue");
        cars[3] = new Car("Tesla", 10, "Electric", "grey");
        cars[4] = new Car("Peugeot", 12, "Diesel", "purple");

        for(Car elem: cars) {
            elem.printCar();
        }

        int index = 0;
        for(int i = 0; i < cars.length; i++) {
            if(cars[i].getNoSeats() > cars[index].getNoSeats()) {
                index = i;
            }
        }

        System.out.println();
        System.out.println("The car with the most seats: ");
        cars[index].printCar();
    }
}