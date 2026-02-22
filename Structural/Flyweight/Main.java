package Structural.Flyweight;

public class Main {
    public static void main(String[] args) {
        // Create a forest with many trees
        Forest forest = new Forest();

        // Add trees of different types at various locations
        forest.plantTree(10, 20, "Oak", "Green", "Rough");
        forest.plantTree(15, 25, "Pine", "Dark Green", "Needle-like");
        forest.plantTree(10, 20, "Oak", "Green", "Rough"); // This will reuse the existing TreeType
        forest.plantTree(20, 30, "Maple", "Red", "Smooth");
        forest.plantTree(22, 33, "Pine", "Dark Green", "Needle-like"); // This will reuse the existing TreeType

        // Draw the forest
        forest.draw();

        // Demonstrate that TreeType objects are reused
        System.out.println("\nNumber of unique tree types created: " + TreeFactory.getTreeTypesCount());
    }

}
