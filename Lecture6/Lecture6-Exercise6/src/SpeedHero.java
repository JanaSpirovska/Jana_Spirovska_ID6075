class SpeedHero extends Superhero {
    public SpeedHero(String heroName) {
        super(heroName);
    }

    @Override
    public void fight() {
        System.out.println(heroName + " moves at lightning speed to dodge attacks and strikes swiftly!");
    }
}
