public class Main {
    public static void main(String[] args) {
        Fish fish = new Fish();
        Lion lion = new Lion();
        Bird bird = new Bird();

        bird.sound();
        bird.move();
        bird.sleep();

        fish.sound();
        fish.move();
        fish.sleep();

        lion.sound();
        lion.move();
        lion.sleep();
    }
}