public class Main {
    public static void main(String[] args) {
       Room[] creatures = new Room[5];
       for (int i = 0; i < creatures.length; i++) {
           creatures[i] = new Room();
       }
       boolean flag = true;
       Player player = new Player(30, 10) ;
       for(int i = 0; i < creatures.length; i++) {
           System.out.println("Encountering creature " + (i + 1));
           boolean resultFight = player.fight(creatures[i]);
           if (resultFight) {
               System.out.println("Player passed room " + (i + 1));
               continue;
           }
           else {
               System.out.println("Player did not pass the room.");
               flag = false;
               break;
           }
       }
       if (flag) {
           System.out.println("Congratulations! You've escaped the dungeon!");
       }
    }
}