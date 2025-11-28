import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        String fileName = "test3.txt";
        SerialisationDef serialisationDef = new SerialisationDef();
        serialisationDef.setProductName("Product");
        serialisationDef.setProductFeature("Feature");
        serialisationDef.setFeatureCount(53);

        //We don't need an instance since they are static
        try {
            SerialisationLib.doSerialise(serialisationDef, fileName); // The exceptions must be handled here
            serialisationDef = (SerialisationDef) SerialisationLib.doDeserialise(fileName);
            System.out.println(serialisationDef);
          } catch (IOException | ClassNotFoundException e) {}
    }
}