public class Main {
    public static void main(String[] args) {
       Circle circle = new Circle(5);
       Cube cube = new Cube(10);
       Square square = new Square(32);

        System.out.println();
       System.out.println("Area of the circle is: " + circle.area());
       System.out.println("Perimeter of the circle is: " + circle.perimeter());
        System.out.println();
       System.out.println("Volume of the cube is: " + cube.volume());
        System.out.println();
       System.out.println("Area of the square is: " + square.area());
       System.out.println("Perimeter of the square is: " + square.perimeter());

    }
}