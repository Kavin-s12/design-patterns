package Behavioral.ChainOfResponsibility.approvers;

import Behavioral.ChainOfResponsibility.PurchaseRequest;

public class Manager extends Approver {
    private static final double MAX_APPROVAL_AMOUNT = 1000.0;

    @Override
    public void processRequest(PurchaseRequest request) {
        if (request.getAmount() <= MAX_APPROVAL_AMOUNT) {
            System.out.println("Manager approved request #" + request.getAmount());
        } else if (nextApprover != null) {
            System.out.println("Manager cannot approve. Forwarding to next approver.");
            nextApprover.processRequest(request);
        } else {
            System.out.println("Request #" + request.getAmount() + " cannot be approved.");
        }
    }
}
