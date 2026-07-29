package model.rooms;

import model.entities.Monster;
import model.items.Item;

import java.util.List;
import java.util.Map;

public class Room {

    private String name;
    private String description;
    private final Map<Direction, Room> exits =
            new EnumMap<Direction, Exit>(Direction.class);
    private List<Item> items;
    private List<Monster> monsters;

    public void room(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {return name;}
    public String getDescription() {return description;}

    public String getExits() {

    }
    public void getExit(String direction) {
        return;
    }
}
