package Behavioral.State;

import Behavioral.State.states.IdleState;
import Behavioral.State.states.VendingMachineState;

public class VendingMachine {
    private VendingMachineState curState;

    public VendingMachine(){
        curState = new IdleState(this);
    }

    public void setCurState(VendingMachineState curState) {
        this.curState = curState;
    }

    public void insertCoin(){
        curState.insertCoin();
    }

    public void ejectCoin(){
        curState.ejectCoin();
    }

    public void selectItem(){
        curState.selectItem();
    }

    public void dispenseItem(){
        curState.dispenseItem();
    }
}
