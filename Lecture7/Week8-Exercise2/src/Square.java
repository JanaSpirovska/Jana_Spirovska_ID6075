public class Square implements TwoDimensionalShape {
public double side;

public Square(double side) {
    this.side = side;
    System.out.println("A new square has been created.");
}
    @Override
    public double area() {
        return side * side;
    }

    @Override
    public double perimeter() {
        return side * 4;
    }
}
