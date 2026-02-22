package Behavioral.State.states;

import Behavioral.State.VendingMachine;

public class IdleState implements VendingMachineState {
    private final VendingMachine vendingMachine;

    public IdleState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void insertCoin() {
        System.out.println("Coin inserted.");
        vendingMachine.setCurState(new HasCoinState(vendingMachine));
    }

    @Override
    public void ejectCoin() {
        System.out.println("No coin to eject.");
    }

    @Override
    public void selectItem() {
        System.out.println("Please insert coin first.");
    }

    @Override
    public void dispenseItem() {
        System.out.println("Please insert coin and select item first.");
    }
}
