public class Car {
    private String type;
    private int noSeats;
    private String fuelType;
    private String colour;


    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getNoSeats() {
        return noSeats;
    }

    public void setNoSeats(int noSeats) {
        this.noSeats = noSeats;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public Car(String type, int noSeats, String fuelType, String colour) {
        this.type = type;
        this.noSeats = noSeats;
        this.fuelType = fuelType;
        this.colour = colour;
    }

    public Car() {
        this.type = "Sedan";
        this.noSeats = 5;
        this.fuelType = "Diesel";
        this.colour = "Black";
    }

    public void printCar() {
        System.out.println("Car details: ");
        System.out.println("Type: " + type);
        System.out.println("Number of seats: " + noSeats);
        System.out.println("Fuel type: " + fuelType);
        System.out.println("Colour: " + colour);
    }
}
