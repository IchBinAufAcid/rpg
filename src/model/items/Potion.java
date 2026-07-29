package model.items;

public class Potion extends Item {

    private String effect;

    public Potion(String name, String description, String effect, String type, boolean consumable) {
        super(name, description, type, consumable);
        this.effect = effect;
    }
    //typ: Potion, Concoction, Soup

    //effekte: Heilung, Regeneration, Wiederstand, Stärke
    public String getEffect() {return effect;}

    public String potionSummary() {
        return "Name: "+getName()+
                "\nDescription: "+getDescription()+
                "\nEffect: "+getEffect()+
                "\nType: "+getType()+
                "\n"+isConsumable()+
                "\n";
    }
}
