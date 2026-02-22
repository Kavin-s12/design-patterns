package Behavioral.ChainOfResponsibility.approvers;

import Behavioral.ChainOfResponsibility.PurchaseRequest;

public abstract class Approver {
    protected Approver nextApprover;

    public void setNextApprover(Approver nextApprover) {
        this.nextApprover = nextApprover;
    }

    public abstract void processRequest(PurchaseRequest request);

}
