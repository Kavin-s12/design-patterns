package Behavioral.State.states;

public interface VendingMachineState {
    void insertCoin();
    void ejectCoin();
    void selectItem();
    void dispenseItem();
}
