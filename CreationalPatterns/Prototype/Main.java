package Prototype;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Initialize with a mutable list or Arrays.asList (which is fixed-size but handled in constructor)
        Soldier soldierOne = new Soldier(100, 10, Arrays.asList("Sword", "Shield"));

        Soldier soldierTwo = soldierOne.clone();

        System.out.println("Original: " + soldierOne);
        System.out.println("Clone:    " + soldierTwo);

        System.out.println("\nAdding Helmet to Clone...");
        soldierTwo.addEquipment("Helmet");

        System.out.println("Original: " + soldierOne);
        System.out.println("Clone:    " + soldierTwo);
    }
}
