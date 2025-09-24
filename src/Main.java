public class Main {
    public static Hero[] createHeroes() {
        Hero hero1 = new Hero(300, 100, "Fireball");
        Hero hero2 = new Hero(600, 35);
        Hero hero3 = new Hero(100, 200, "Water");


        Hero[] heroes = {hero1, hero2, hero3};


        return heroes;
    }

    public static void main(String[] args) {
        Boss boss = new Boss();
        boss.setHealth(1000);
        boss.setDamage(200);
        boss.setDefenceType("Fire");

        System.out.println("BOSS Information");
        boss.bossInfo();


        Hero[] heroes = createHeroes();


        System.out.println("Heroes Information:");
        for (Hero hero : heroes) {
            hero.printHeroInfo();
        }
    }
}
