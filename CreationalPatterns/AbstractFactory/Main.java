package AbstractFactory;

import AbstractFactory.factories.MACUIFactory;
import AbstractFactory.factories.UserInterfaceFactory;
import AbstractFactory.factories.WindowsUIFactory;

public class Main {
    public static void main(String[] args) {
        // 1. Detect the OS
        String osName = System.getProperty("os.name").toLowerCase();
        System.out.println("Detected OS: " + osName);

        UserInterfaceFactory factory;

        // 2. Initialize the correct factory based on the OS
        if (osName.contains("win")) {
            factory = new WindowsUIFactory();
        } else if (osName.contains("mac")) {
            factory = new MACUIFactory();
        } else {
            // Default behavior for other OS (e.g., Linux)
            System.out.println("Unknown OS, defaulting to Windows for demo.");
            factory = new WindowsUIFactory();
        }

        // 3. Create the Application with the chosen factory
        Application app = new Application(factory);

        // 4. Run the logic
        app.render();
    }
}
