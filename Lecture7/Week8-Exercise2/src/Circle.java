import static java.lang.Math.pow;
public class Circle implements TwoDimensionalShape {
public double radius;

public Circle(double radius) {
    this.radius = radius;
    System.out.println("A new circle has been created!");
}

    @Override
    public double area() {
        return Math.PI * pow(radius,2);
    }

    @Override
    public double perimeter() {
         return 2 * Math.PI * radius;
    }
}



