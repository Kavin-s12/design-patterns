package Behavioral.State.states;

import Behavioral.State.VendingMachine;

public class HasCoinState implements VendingMachineState {
    private final VendingMachine vendingMachine;

    public HasCoinState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void insertCoin() {
        System.out.println("Coin already inserted.");
    }

    @Override
    public void ejectCoin() {
        System.out.println("Coin ejected.");
        vendingMachine.setCurState(new IdleState(vendingMachine));
    }

    @Override
    public void selectItem() {
        System.out.println("Item selected.");
        vendingMachine.setCurState(new DispenseItemState(vendingMachine));
    }

    @Override
    public void dispenseItem() {
        System.out.println("Please select item first.");
    }
}
