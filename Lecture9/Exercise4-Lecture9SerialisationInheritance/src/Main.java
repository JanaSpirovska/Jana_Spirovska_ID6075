import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        String fileName = "test4.txt";
        Child child = new Child();
        child.setProductID(4343);
        child.setProductName("ProdName");
        child.setBrand("Brand");

        try {
            SerialisationLib.doSerialise(child, fileName);
            Child child1 = (Child) SerialisationLib.doDeserialise(fileName);
            System.out.println(child1);
        } catch(IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}