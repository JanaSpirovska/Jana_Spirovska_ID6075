import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        int columns;
        int rows;
        int [][] matrix;

        InputStreamReader inputStreamReader = new InputStreamReader(System.in);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);

        try {
            System.out.println("Enter the number of columns: ");
            columns = Integer.parseInt(bufferedReader.readLine());
            System.out.println("Enter the number of rows: ");
            rows = Integer.parseInt(bufferedReader.readLine());

            matrix = new int[rows][columns];
            int sum = 0;
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < columns; j++) {
                    matrix[i][j] = Integer.parseInt(bufferedReader.readLine());
                    sum += matrix[i][j];
                }
            }
            double average = (double) sum / (rows * columns);
            System.out.println("The sum is: " + sum);
            System.out.println("The average is: " + average);

        } catch (IOException exception) {
            exception.printStackTrace();
        } catch (NumberFormatException e) {
            System.out.println("Invalid input...");
        }


    }
}