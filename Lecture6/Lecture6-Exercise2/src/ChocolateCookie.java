public class ChocolateCookie extends Cookie {
    protected double percentChocolate;

    public ChocolateCookie() {
        super();
        this.percentChocolate = 50.0;
    }

    public ChocolateCookie(double weight, String shape, double percentChocolate) {
        super(weight,shape);
        this.percentChocolate = percentChocolate;
    }

    @Override
    public void print() {
        super.print();
        System.out.println("Chocolate Percentage: " + percentChocolate + "%");
    }
}
