import java.io.*;

public class Main {
    public static void main(String[] args) {
        String fileName = "test1.txt";
        Example example = new Example("Test", 20);

        example.name = "New name";
        example.transientInt = 587395;
        Example.staticInt = 40;

        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileName);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(example);
            System.out.println("Object serialised, before deserialised.");

            print(example);
            System.out.println("After deserialisation: ");

            FileInputStream fileInputStream = new FileInputStream(fileName);
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
            Example result = (Example) objectInputStream.readObject();
            print(result);
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
    public static void print(Example e) {
        System.out.println("Name: " + e.name);
        System.out.println("Age: " + e.age);
        System.out.println("TransientInt: " + e.transientInt);
        System.out.println("StaticValue: " + e.staticInt);
    }
}