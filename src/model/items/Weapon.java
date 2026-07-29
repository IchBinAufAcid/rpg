package model.items;

public class Weapon extends Item {
    private int weaponDamage;

    public Weapon(String name, String description, String type, int weaponDamage, boolean consumable) {
        super(name, description, type, consumable);
        this.weaponDamage = weaponDamage;
    }
    //typ: Sharp, Blunt

    public int getWeaponDamage() {return weaponDamage;}

    public String potionSummary() {
        return "Name: "+getName()+
                "\nDescription: "+getDescription()+
                "\nDamage: "+getWeaponDamage()+
                "\nType: "+getType()+
                "\n"+isConsumable()+
                "\n";
    }
}
