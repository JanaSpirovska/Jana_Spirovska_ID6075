public class Main {
    public static void main(String[] args) {
        Magic_Box pandora = new Magic_Box();
        System.out.println("Generated list: ");
        for(int o = 0; o < pandora.getRandomNumbers().length; o++) {
            System.out.println(pandora.getRandomNumbers()[o] + " ");
        }
        System.out.println();
        System.out.println("Even number count: " + pandora.findEven());
        System.out.println("Average: " + pandora.calculateAVG());
    }
}