import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class Main {
    public static void main(String[] args) {
        try {
            Test test = new Test();
            Class obj = test.getClass();
            System.out.println("Class name: " + obj.getName());
            System.out.println("Class modifier: " + Modifier.toString(obj.getModifiers()));

            Constructor[] constructors = obj.getConstructors();
            for (Constructor constructor : constructors) {
                System.out.println("Constructor name: " + constructor.getName());
            }

            Method method1Invoke = obj.getMethod("method1");
            method1Invoke.invoke(test);

            Method method2Invoke = obj.getMethod("method2", int.class);
            method2Invoke.invoke(test, 5);

            Method method3Invoke = obj.getDeclaredMethod("method3");
            method3Invoke.setAccessible(true); // Makes the private method accessible
            method3Invoke.invoke(test); // The method invokes the test object!

        } catch (Exception e) {
            System.out.println("An exception occurred...");
            e.printStackTrace();
        }
    }
}