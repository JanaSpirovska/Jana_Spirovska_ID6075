import java.io.*;

public class Example implements Externalizable {
    transient int transientInt;
    static int staticInt;
    String name;
    int age;

    public Example(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Example(int transientInt, String name, int age) {
        this.transientInt = transientInt;
        this.name = name;
        this.age = age;
    }


    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeObject(name);
        out.writeInt(age);
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        name = (String) in.readObject(); //We cast it since it's an object instead of a string
        age = in.readInt();
    }
}
