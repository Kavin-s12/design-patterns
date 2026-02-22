package Behavioral.ChainOfResponsibility.approvers;

import Behavioral.ChainOfResponsibility.PurchaseRequest;

public class Director extends Approver {
    private static final double MAX_APPROVAL_AMOUNT = 5000.0;

    @Override
    public void processRequest(PurchaseRequest request) {
        if (request.getAmount() <= MAX_APPROVAL_AMOUNT) {
            System.out.println("Director approved request #" + request.getAmount());
        } else if (nextApprover != null) {
            System.out.println("Director cannot approve. Forwarding to next approver.");
            nextApprover.processRequest(request);
        } else {
            System.out.println("Request #" + request.getAmount() + " cannot be approved.");
        }
    }
}
