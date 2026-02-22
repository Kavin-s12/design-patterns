package Behavioral.ChainOfResponsibility.approvers;

import Behavioral.ChainOfResponsibility.PurchaseRequest;

public class CEO extends Approver {
    private static final double MAX_APPROVAL_AMOUNT = 10000.0;

    @Override
    public void processRequest(PurchaseRequest request) {
        if (request.getAmount() <= MAX_APPROVAL_AMOUNT) {
            System.out.println("CEO approved request #" + request.getAmount());
        } else {
            System.out.println("Request #" + request.getAmount() + " cannot be approved.");
        }
    }

}
