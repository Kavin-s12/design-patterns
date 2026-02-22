package Behavioral.TemplateMethod;

public class CSVParser extends DataParser{
    @Override
    protected void readData() {
        System.out.println("Reading data from CSV file.");
    }

    @Override
    protected void processData() {
        System.out.println("Processing CSV data.");
    }

    @Override
    protected void generateReport() {
        System.out.println("Generating report from CSV data.");
    }
}
