public class Dog extends Animal {
    private String type;
    public String colour;

    public Dog(int age) {

    }

    public void display() {
        System.out.println("This is a dog." );
    }

    private void makeSound() {
        System.out.println("Woof woof!");
    }

}
