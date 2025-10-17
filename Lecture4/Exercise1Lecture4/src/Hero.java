public class Hero {
    private int health;
    private int strength;

    public Hero(int health, int strength) {
        this.health = health;
        this.strength = strength;
    }

    public void displayStats() {
        System.out.println("Hero status: ");
        System.out.println("Health: " + health);
        System.out.println("Strength: " + strength);
    }

    public void takeDamage(int damage) {
        if (damage < health) {
            health = health - damage;
        }
        else {
            health = 0;
        }
    }

    public void powerUp(int value) {
        strength = strength + value;
    }


}