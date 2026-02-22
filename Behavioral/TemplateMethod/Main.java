package Behavioral.TemplateMethod;

public class Main {
    public static void main(String[] args){
        System.out.println("---- CSV Parse ----");
        DataParser csvParser = new CSVParser();
        csvParser.parseDataAndGenerateReport();

        System.out.println("\n---- JSON Parse ----");

        DataParser jsonParser = new JSONParser();
        jsonParser.parseDataAndGenerateReport();
    }
}
