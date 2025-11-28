public class Main {
    public static void main(String[] args) {
       String fileName = "test2.txt";
       Student student = new Student("Student", "53434325", 3754, 4343);

       StudentFileStream studentFileStream = new StudentFileStream();
       studentFileStream.writeToFile(student, fileName);

       studentFileStream.readFromFile(fileName); // Just transient variables are not saved, they are not included in the serialisation process
    }
}