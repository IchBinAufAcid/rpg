package model.entities;

import model.items.*;

public class Monster extends Entity {

    private String description;
    private String drop;

    public Monster(String name, int maxHp, int damage, String description) {
        super(name, maxHp, damage);
        this.description = description;
    }
    //isBoss
    public void isBoss(int maxHp, int damage) {}
}
