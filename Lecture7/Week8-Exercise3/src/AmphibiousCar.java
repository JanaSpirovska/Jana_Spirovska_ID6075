public class AmphibiousCar implements Vehicle,GroundTransport {
    private double fuelCapacity;
    private int passengerCapacity;
    private String terrainType;

    public AmphibiousCar(double fuelCapacity, int passengerCapacity, String terrainType) {
        this.fuelCapacity = fuelCapacity;
        this.passengerCapacity = passengerCapacity;
        this.terrainType = terrainType;
    }

    @Override
    public double getFuelCapacity() {
        return fuelCapacity;
    }

    @Override
    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    @Override
    public void drive() {
        System.out.println("The amphibious car drives on " + terrainType + " terrain type.");
    }

    @Override
    public String getTerrainType() {
        return terrainType;
    }

}
