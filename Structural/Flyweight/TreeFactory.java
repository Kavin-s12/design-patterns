package Structural.Flyweight;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TreeFactory {
    private static final Map<String, TreeType> treeTypes = new ConcurrentHashMap<>();

    public static TreeType getTreeType(String name, String color, String texture) {
        String key = name + "-" + color + "-" + texture;
        
        // computeIfAbsent is atomic in ConcurrentHashMap, ensuring we never create duplicates
        // even if two threads ask for "Oak" at the exact same nanosecond.
        return treeTypes.computeIfAbsent(key, k -> {
            System.out.println("Creating new TreeType: " + name);
            return new TreeType(name, color, texture);
        });
    }

    public static int getTreeTypesCount() {
        return treeTypes.size();
    }
}
