public class Main {
    public static void main(String[] args) {

    Superhero[] heroes = new Superhero[5];
    heroes[0] = new FlyingHero("Sky");
    heroes[1] = new StrengthHero("Hulk");
    heroes[2] = new SpeedHero("Flash");
    heroes[3] = new FlyingHero("Aeria");
    heroes[4] = new StrengthHero("Thor");

    for(Superhero hero : heroes) {
        hero.fight();
    }
 }
}