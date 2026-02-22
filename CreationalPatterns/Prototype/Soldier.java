package Prototype;

import java.util.ArrayList;
import java.util.List;

public class Soldier implements Cloneable {
    private int health;
    private int damage;
    private List<String> equipment;

    public Soldier(int health, int damage, List<String> equipment) {
        this.health = health;
        this.damage = damage;
        // Create a new ArrayList to ensure it is mutable and independent
        this.equipment = new ArrayList<>(equipment);
    }

    public int getHealth() {
        return health;
    }

    public int getDamage() {
        return damage;
    }

    public List<String> getEquipment() {
        return equipment;
    }

    public void addEquipment(String item) {
        this.equipment.add(item);
    }

    @Override
    public Soldier clone() {
        try {
            // 1. Shallow copy via super.clone()
            Soldier cloned = (Soldier) super.clone();
            // 2. Deep copy the mutable list
            cloned.equipment = new ArrayList<>(this.equipment);
            return cloned;
        } catch (CloneNotSupportedException e) {
            System.out.println("Error during clone: " + e.getMessage());
        }
        return null;
    }

    @Override
    public String toString() {
        return "Soldier [health=" + health + ", damage=" + damage + ", equipment=" + equipment + "]";
    }
}
