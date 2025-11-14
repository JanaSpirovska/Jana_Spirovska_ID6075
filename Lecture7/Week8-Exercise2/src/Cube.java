import static java.lang.Math.pow;

public class Cube implements ThreeDimensionalShape {
public double side;

public Cube(double side) {
    this.side = side;
    System.out.println("A new cube has been created.");
}

    @Override
    public double volume() {
       return pow(side,3);
    }
}
