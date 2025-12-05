import java.util.ArrayList;
import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Integer> initialList = Arrays.asList(2, 3, 4, 5);
        System.out.println(squareList(initialList));

        initialList = initialList.stream().map(num -> num * num).collect(Collectors.toList());
        System.out.println(initialList);

        IntSummaryStatistics statistics = initialList.stream().mapToInt(n -> n).summaryStatistics();
        statistics.getSum();
        statistics.getMax();

        List<String> letters = Arrays.asList("a", "b", "c", "d", "e");
        letters = letters.stream().map(letter -> letter.toUpperCase()).collect(Collectors.toList());

        letters.stream().map(letter -> letter.toUpperCase()).forEach(letter -> System.out.print(letter + " "));

        letters.stream().map(letter -> letter.toUpperCase()).forEach(System.out::print);
    }

    public static List<Integer> squareList(List<Integer> list){
        List<Integer> result = new ArrayList<>();
        for(Integer num : list){
            result.add(num * num);
        }
        return result;
    }
}