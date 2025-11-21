import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class Main {
    public static void main(String[] args) {
        try {
        Dog dog = new Dog(5);
        Class obj = dog.getClass();
        System.out.println("Class name: " + obj.getName());
        System.out.println("Class modifier: " +  Modifier.toString(obj.getModifiers()));
        System.out.println("Class modifier count: " + obj.getModifiers());//Representation of private, protected,public as an integer value. It does the current mapping.
        System.out.println("Parent class name: " + obj.getSuperclass().getName());
        Constructor[] constructors = obj.getDeclaredConstructors(); // The "declared" returns all public,protected and private constructors.
        for (Constructor constructor : constructors) {
            System.out.println("Constructor name: " + constructor.getName());
            System.out.println("Constructor modifier: " + Modifier.toString(constructor.getModifiers()));
            System.out.println("Constructor number of parameters: " + constructor.getParameterCount());
        }

        Method[] methods = obj.getDeclaredMethods();
        for (Method method : methods) {
            System.out.println("Method name: " + method.getName());
            System.out.println("Method modifier: " + Modifier.toString(method.getModifiers()));
            System.out.println("Method return type: " + method.getReturnType());
        }


        Field typeField = obj.getDeclaredField("type");
            System.out.println("Field name: " + typeField.getName());
            System.out.println("Field type modifier: " + Modifier.toString(typeField.getModifiers()));
            typeField.setAccessible(true); // Changes the instance variable from private to public
            typeField.set(dog, "labrador");
            System.out.println("Type field value: " + typeField.get(dog));

            Field colourField = obj.getField("colour");
            System.out.println("Field name: " + colourField.getName());
            System.out.println("Field colour modifier: " + Modifier.toString(colourField.getModifiers()));
            colourField.setAccessible(true); // Changes the instance variable from private to public
            colourField.set(dog, "brown");
            System.out.println("Colour field value: " + colourField.get(dog));

    } catch (Exception e) {
        e.printStackTrace();
    }
    }
}