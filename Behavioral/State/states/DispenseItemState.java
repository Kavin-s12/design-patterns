package Behavioral.State.states;

import Behavioral.State.VendingMachine;

public class DispenseItemState implements VendingMachineState {
    private final VendingMachine vendingMachine;

    public DispenseItemState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void insertCoin() {
        System.out.println("Please wait, dispensing item.");
    }

    @Override
    public void ejectCoin() {
        System.out.println("Cannot eject while dispensing.");
    }

    @Override
    public void selectItem() {
        System.out.println("Already dispensing.");
    }

    @Override
    public void dispenseItem() {
        System.out.println("Dispensing item... Done!");
        vendingMachine.setCurState(new IdleState(vendingMachine));
    }
}
