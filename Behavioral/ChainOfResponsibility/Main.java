package Behavioral.ChainOfResponsibility;

import Behavioral.ChainOfResponsibility.approvers.*;

public class Main {
    public static void main(String[] args) {
        // Create approvers
        Manager manager = new Manager();
        Director director = new Director();
        CEO ceo = new CEO();

        // Set up the chain of responsibility
        manager.setNextApprover(director);
        director.setNextApprover(ceo);

        // Create purchase requests
        PurchaseRequest request1 = new PurchaseRequest(500.0);
        PurchaseRequest request2 = new PurchaseRequest(2500.0);
        PurchaseRequest request3 = new PurchaseRequest(7000.0);
        PurchaseRequest request4 = new PurchaseRequest(12000.0);

        // Process requests
        System.out.println("Processing Request 1 (Amount: 500.0):");
        manager.processRequest(request1);
        System.out.println("\nProcessing Request 2 (Amount: 2500.0):");
        manager.processRequest(request2);
        System.out.println("\nProcessing Request 3 (Amount: 7000.0):");
        manager.processRequest(request3);
        System.out.println("\nProcessing Request 4 (Amount: 12000.0):");
        manager.processRequest(request4);
    }

}
