package Behavioral.TemplateMethod;

public class JSONParser extends DataParser{
    @Override
    protected void readData() {
        System.out.println("Reading data from JSON file.");
    }

    @Override
    protected void processData() {
        System.out.println("Processing JSON data.");
    }

    @Override
    protected void generateReport() {
        System.out.println("Generating report from JSON data.");
    }
}
