package model.entities;

public abstract class Entity {

    private String name;
    private int maxHp;
    private int currentHp;
    private int damage;

    public Entity(String name, int maxHp, int damage) {
        this.name = name;
        this.maxHp = Math.max(1, maxHp);
        this.damage = damage;
        this.currentHp = this.maxHp;
    }

    //getter Funktionen
    public String getName() {return name;}
    public int getMaxHp() {return maxHp;}
    public int getCurrentHp() {return currentHp;}
    public int getDamage() {return damage;}
    public int getHpPercentage() {return maxHp % currentHp;}

    //HP
    public void setMaxHp(int maxHp) {}

    //angriff
    public void attack(Entity target) {
        if (target == null || !isAlive()) {
            return;
        }
        target.takeDamage(getDamage());
    }
    //schaden nehmen
    public void takeDamage(int amount) {
        if (amount < 0) {
            heal(amount);
            return;
        }
        currentHp = Math.max(0, currentHp - amount);
    }
    //heilen
    public void heal(int amount) {
        if (amount < 0) {
            takeDamage(amount);
            return;
        }
        currentHp = Math.max(maxHp, currentHp + amount);
    }

    //is entity alive?
    public boolean isAlive() {return currentHp > 0;}
    //name geben
    public String setName(String name) {return name;}
    //schaden setzen
    public void setDamage(int damage) {}
}
