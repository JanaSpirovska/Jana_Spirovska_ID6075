import java.nio.file.Paths;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        char[][] matrix = new char[3][3];
        generateMatrix(matrix);
        output_matrix(matrix);
        int resultX = countLines(matrix, 'X');
        int resultO = countLines(matrix, 'O');
        announceWinner(resultX, resultO);
    }

    public static void generateMatrix(char[][] matrix){
        Random random = new Random();
        for(int i = 0; i < 3; i++){
            for (int j = 0; j <3 ; j++){
                matrix[i][j] = random.nextBoolean() ? 'X' : 'O';
            }
        }
    }
    public static void output_matrix(char[][] mat){
        for(char[] row:mat){
            for(char elem:row){
                System.out.print(elem + " ");
            }
            System.out.println();
        }
    }

    public static int countLines(char[][] matrix, char symbol) {
        int countLines = 0;
        for (int i = 0; i < 3; i++) {
            if (matrix[i][0] == symbol && matrix[i][1] == symbol && matrix[i][2] == symbol) {
                countLines++;
            }
        }
        for (int j = 0; j < 3; j++) {
            if (matrix[0][j] == symbol && matrix[1][j] == symbol && matrix[2][j] == symbol) {
                countLines++;
            }
        }
        if (matrix[0][0] == symbol && matrix[1][1] == symbol && matrix[2][2] == symbol) {
            countLines++;
        }
        if (matrix[2][0] == symbol && matrix[1][1] == symbol && matrix[0][2] == symbol) {
            countLines++;
        } else {
            return countLines;
        }
        return countLines;
    }

    public static void announceWinner ( int countX, int countO){
        if (countX > countO) {
            System.out.println("X wins " + countX + " matches");
        } else if (countX < countO) {
            System.out.println("O wins " + countO + " matches");
        }
    }
}