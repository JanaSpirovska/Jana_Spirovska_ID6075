public class FlyingCar implements Vehicle, GroundTransport, AirTransport{
    private double fuelCapacity;
    private int passengerCapacity;
    private String terrainType;
    private double maxAltitude;

    public FlyingCar(double fuelCapacity, int passengerCapacity, String terrainType, double maxAltitude) {
        this.fuelCapacity = fuelCapacity;
        this.passengerCapacity = passengerCapacity;
        this.terrainType = terrainType;
        this.maxAltitude = maxAltitude;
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
        System.out.println("Flying car drives smoothly.");
    }

    @Override
    public String getTerrainType() {
        return terrainType;
    }

    @Override
    public void fly() {
        System.out.println("Flying car flies up to " + maxAltitude + " metres.");
    }

    @Override
    public double getMaxAltitude() {
        return maxAltitude;
    }
}
