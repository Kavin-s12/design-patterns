package Behavioral.TemplateMethod;

public abstract class DataParser {
    // Template Method: Defines the skeleton of the algorithm
    // It is final so subclasses cannot change the structure
    public final void parseDataAndGenerateReport() {
        readData();
        processData();
        analyze(); // Common step
        generateReport();
        closeFile(); // Common step
    }

    // Abstract steps: Subclasses MUST implement these
    protected abstract void readData();
    protected abstract void processData();
    protected abstract void generateReport();

    // Concrete steps: Common logic shared by all subclasses
    protected void analyze(){
        System.out.println("Analyzing data...");
    }

    protected void closeFile(){
        System.out.println("Closing the file");
    }
}
