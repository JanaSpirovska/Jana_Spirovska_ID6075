import java.util.Random;
public class Room {
    private int creatureStrength;
    private int creatureHealth;

    public Room() {
        Random random = new Random();
        creatureStrength = random.nextInt(50);
        creatureHealth = random.nextInt(100);
    }

    public int getCreatureStrength() {
        return creatureStrength;
    }

    public void setCreatureStrength(int creatureStrength) {
        this.creatureStrength = creatureStrength;
    }

    public int getCreatureHealth() {
        return creatureHealth;
    }

    public void setCreatureHealth(int creatureHealth) {
        this.creatureHealth = creatureHealth;
    }
}
