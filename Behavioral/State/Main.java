package Behavioral.State;

public class Main {
    public static void main(String[] args) {
        VendingMachine vendingMachine = new VendingMachine();

        vendingMachine.insertCoin();
        vendingMachine.selectItem();
        vendingMachine.dispenseItem();

        System.out.println("\n--- Attempting invalid operations ---");
        vendingMachine.ejectCoin();
        vendingMachine.selectItem();
        vendingMachine.dispenseItem();

        System.out.println("\n--- Another scenario ---");
        vendingMachine.insertCoin();
        vendingMachine.ejectCoin();
        vendingMachine.selectItem();
    }

}
