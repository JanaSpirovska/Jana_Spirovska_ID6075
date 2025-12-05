import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        List<String> names = Arrays.asList("AName", "BName", "CName", "DName");
        List<Student> students = names.stream().map(name -> createStudent(name,
                random.nextInt(10000 - 1) + 1,
                (random.nextInt(30 - 18 ) + 18))).collect(Collectors.toList());
        students.stream().forEach(student -> printStudent(student));

        System.out.println("///");
        students.stream().filter(student -> student.getName().startsWith("B")).forEach(student -> printStudent(student));

        Predicate<Student> p1 =  student -> student.getAge() < 25;
        boolean result2 = students.stream().allMatch(p1);
        boolean result3 = students.stream().noneMatch(p1);
        System.out.println("Are all the students older than 25? " + result3);

        System.out.println("Are all the students younger than 25? : " + students.stream().allMatch(student -> student.getAge() < 25));

        System.out.println("Is at least one of the students younger than 25? : " + students.stream().anyMatch(p1));

    }

    public static Student createStudent(String name, int indexNum, int age){
        return new Student(name, indexNum, age);
    }

    public static void printStudent(Student student){
        System.out.println("Name: " + student.getName());
        System.out.println("Index: " + student.getIndexNum());
        System.out.println("Age: " + student.getAge());
    }
}