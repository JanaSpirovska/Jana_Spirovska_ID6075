public class Main {
    public static void main(String[] args) {
        Hero hero = new Hero(100, 50);
        hero.displayStats();
        hero.takeDamage(30);
        hero.powerUp(60);

        hero.displayStats();
    }
}