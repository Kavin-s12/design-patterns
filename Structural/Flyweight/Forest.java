package Structural.Flyweight;

import java.util.*;

public class Forest {
    // A list to hold all the trees in the forest
    private final List<Tree> trees = new ArrayList<>();

    // Method to plant a new tree
    public void plantTree(int x, int y, String name, String color, String texture) {
        // Get the TreeType from the factory (reusing existing types or creating new ones)
        TreeType type = TreeFactory.getTreeType(name, color, texture);
        // Create a new Tree instance with its unique position and the shared TreeType
        Tree tree = new Tree(x, y, type);
        trees.add(tree);
    }

    // Method to draw all trees in the forest
    public void draw() {
        System.out.println("Drawing the forest:");
        for (Tree tree : trees) {
            tree.draw();
        }
    }

}
