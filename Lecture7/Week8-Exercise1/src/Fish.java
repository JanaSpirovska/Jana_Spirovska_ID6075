public class Fish implements Animal {

    @Override
    public void sound() {
        System.out.println("The fish glup glups");
    }

    @Override
    public void move() {
        System.out.println("The fish swims swiftly in the depths of the ocean!");
    }

    @Override
    public void sleep() {
        System.out.println("The fish sleeps soundly in between the coral reefs.");
    }
}
