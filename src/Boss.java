public class Boss {
    private int health;
    private int damage;
    private String DefenceType;

    public int getHealth() {
        return health;
    }

    public int getDamage() {
        return damage;
    }

    public String getDefenceType() {
        return DefenceType;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public void setDefenceType(String DefenceType) {
        this.DefenceType = DefenceType;
    }

    public void bossInfo(){
        System.out.println("HEALTH: " + health + " DAMAGE: " + damage + " DEFENCE: " + DefenceType);
    }
}
