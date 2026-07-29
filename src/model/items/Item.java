package model.items;

public abstract class Item {
    private String name;
    private String description;
    private String type;
    private boolean consumable;

    public Item(String name, String description, String type, boolean consumable) {
        this.name = name;
        this.description = description;
        this.type = type;
    }

    public String getName() {return name;}
    public String getDescription() {return description;}
    public String getType() {return  type;}

    public String isConsumable() {
        if (consumable) {
            return "This is consumable";
        } else {
            return "This is not consumable";
        }
    }
}
