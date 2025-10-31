public class Cookie {
    protected String shape;
    protected double weight; // Measured in grams

    public Cookie() {
        this.weight = 50.0;
        this.shape = "Round";
    }

    public Cookie(double weight, String shape) {
        this.weight = weight;
        this.shape = shape;
    }
    public void print() {
        System.out.println("Cookie details: ");
        System.out.println("Shape: " + shape);
        System.out.println("Weight: " + weight + " grams.");
    }
}
