package model.entities;

import model.items.*;
import java.util.ArrayList;
import java.util.List;

public class Player extends Entity {

    private Weapon equippedWeapon;
    private int lvl;
    private int gold;

    public Player(String name, int maxHp, int damage, int lvl, int gold) {
        super(name, maxHp, damage);
        this.lvl = lvl;
        this.gold = gold;

    }
    //ausgerüstete Waffe
    public Weapon getEquippedWeapon() {return equippedWeapon;}
    public int getTotalDamage() {
        int weaponDamage = (equippedWeapon == null) ? 0 : equippedWeapon.getWeaponDamage();
        return getDamage() + weaponDamage;}

    //level
    public int getLvl() {return lvl;}
    public void levelUp() {
        this.lvl++;
        setMaxHp(getMaxHp() + 10);
        setDamage(getTotalDamage() + 10);
        heal(30);
    }

    //gold
    public int getGold() {return gold;}
    public void setGold(int gold) {};
    public void addGold(int amount) {if (amount < 0) {return;} gold = gold + amount;}
    public void remGold(int amount) {
        if (amount < 0) {
            return;}
        if (getGold() - amount < 0) {
            setGold(0);
            return;}
        gold = gold - amount;
    }
    //Stat Summary
    public String getStatsSummary() {
        return  "Name: "+getName()+
                "\nLevel: "+getLvl()+
                "\nHealth Points: "+getCurrentHp()+
                "\nAttack Damage: "+getTotalDamage()+
                "\nGold: "+getGold()+
                "\n";
    }
}
