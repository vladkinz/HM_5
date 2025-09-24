public class Hero {
        private int damage;
        private int health;
        private String SuperAbility;

        public Hero(int health, int damage, String ability) {

            this.health = health;
            this.damage = damage;
            this.SuperAbility = ability;
        }


        public Hero(int health, int damage) {
            this.health = health;
            this.damage = damage;
        }


        public int getDamage() {
            return this.damage;
        }

        public int getHealth() {
            return this.health;
        }

        public String getSuperAbility() {
            return this.SuperAbility;
        }

        public void printHeroInfo() {
            System.out.println("DAMAGE: " + getDamage() + " HEALTH: " + getHealth() + " ABILITY: " + getSuperAbility());
        }

    }
