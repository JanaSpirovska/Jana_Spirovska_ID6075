import java.util.Random;
public class Magic_Box {

    private int[] randomNumbers;

    public int[] getRandomNumbers() {
        return randomNumbers;
    }

    public void setRandomNumbers(int[] randomNumbers) {
        this.randomNumbers = randomNumbers;
    }

    public Magic_Box() {
        Random random = new Random();
        randomNumbers = new int[10];
        for(int i = 0; i < randomNumbers.length; i++) {
            randomNumbers[i] = random.nextInt(1,101); // Starts from 1 and goes up to 100, can also be written like: (bound: 100) + 1
        }
    }
    public int findEven() {
        int countEven = 0;
        for(int j = 0; j < randomNumbers.length; j++) {
            if(randomNumbers[j] % 2 == 0) {
                countEven++;
            }
        }
        return countEven;
    }

    public double calculateAVG() {
        double average = 0;
        int sum = 0;
        for(int number : randomNumbers) {
            sum = sum + number;
        }
        average = (double) sum / randomNumbers.length; // We cast the sum variable, turning it into a double type
        return average;
    }
}
