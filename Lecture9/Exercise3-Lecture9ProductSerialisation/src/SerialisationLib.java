import java.io.*;

public class SerialisationLib {
    //This class contains the methods for serialisation and deserialisation

    public static void doSerialise (Object object, String fileName) throws IOException {
            FileOutputStream fileOutputStream = new FileOutputStream(fileName);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(object);
    }

    public static Object doDeserialise(String fileName) throws IOException, ClassNotFoundException {

        FileInputStream fileInputStream = new FileInputStream(fileName);
        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
        return objectInputStream.readObject(); // We don't need to cast it because this is for each object!
    }
}
