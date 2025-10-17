public class Player {
    private int strength;
    private int health;

    public Player(int strength, int health) {
        this.strength = strength;
        this.health = health;
    }

    public boolean fight(Room room) {
        System.out.println("Encountered creature... ");
        if (strength > room.getCreatureStrength()) {
            return true;
        } else {
            System.out.println("Creature attacks amd takes " + room.getCreatureStrength() + " from player health ");
            health = health - room.getCreatureStrength();
            if (health > 0) {
                System.out.println("The player survived with remaining" + health + " health.");
                return true;
            } else {
                System.out.println("The player was defeated by the creature...");
                return false;
            }
        }
    }
}
