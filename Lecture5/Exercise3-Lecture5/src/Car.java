public class Car {
    private Engine engine;
    private Door[] doors;
    private Wheel[] wheels;


    public Car(int doorNumber, int wheelNumber) {
        engine = new Engine();
        doors = new Door[doorNumber];
        wheels = new Wheel[wheelNumber];

        for (int i = 0; i < doorNumber; i++) {
            doors[i] = new Door();
        }

        for (int i = 0; i < doorNumber; i++) {
            wheels[i] = new Wheel();
        }

    }

    boolean isTrunkOpen = false;
    public void openTrunk() {
        if(!isTrunkOpen) {
            isTrunkOpen = true;
        }
        else {
            System.out.println("Trunk already opened.");
        }
    }

    public void startEngine() {
        engine.start();
    }

    public void stopEngine() {
        engine.stop();
    }

    public void inflateWheel(int index) {
       wheels[index].inflate();
    }

    public void openAllDoors() {
        for (Door door : doors) {
            door.open();
        }
    }

    public void closeAllDoors() {
        for (Door door : doors) {
            door.close();
        }
    }

}
