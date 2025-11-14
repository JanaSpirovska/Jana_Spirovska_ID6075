public class Main {
    public static void main(String[] args) {
        AmphibiousCar amphibiousCar = new AmphibiousCar(30.00,4,"Grass");
        FlyingCar flyingCar = new FlyingCar(50.00,4,"Air", 90);
        SpaceShuttle spaceShuttle = new SpaceShuttle(90.00,4,400,3.32);

        amphibiousCar.drive();
        amphibiousCar.getTerrainType();

        flyingCar.drive();
        flyingCar.getPassengerCapacity();
        flyingCar.getMaxAltitude();

        spaceShuttle.fly();
        spaceShuttle.getOrbitRange();

    }
}