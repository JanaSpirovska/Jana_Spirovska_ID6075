public class Main {
    public static void main(String[] args) {

        Animal[] zoo = new Animal[5];
        //zoo[0] = new Animal("GenericName");
        zoo[0] = new Lion("Simba");
        zoo[1] = new Dog("Max");
        zoo[2] = new Lion("Mufasa");
        zoo[3] = new Frog("Freddy");
        zoo[4] = new SaraMountainDog("Betty");

        for (Animal animal : zoo) {
            animal.onomatopoeia();

            if (animal instanceof SaraMountainDog) {
                ((SaraMountainDog) animal).traits();
            }
        }
    }
}