public class Bird implements Animal {

    @Override
    public void sound() {
        System.out.println("The bird chirps loudly.");
    }

    @Override
    public void move() {
        System.out.println("The bird soars through the sky.");
    }

    @Override
    public void sleep() {
        System.out.println("The bird sleeps softly in the nest.");
    }
}
