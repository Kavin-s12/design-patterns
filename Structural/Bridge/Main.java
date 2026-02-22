package Structural.Bridge;

import Structural.Bridge.abstraction.AdvancedRemote;
import Structural.Bridge.abstraction.NormalRemote;
import Structural.Bridge.abstraction.Remote;
import Structural.Bridge.implementation.Device;
import Structural.Bridge.implementation.Radio;
import Structural.Bridge.implementation.TV;

public class Main {
    public static void main(String[] args) {
        // 1. Testing TV
        Device tv = new TV();
        Remote normalRemote = new NormalRemote(tv);
        AdvancedRemote advancedRemoteTV = new AdvancedRemote(tv);

        System.out.println("--- Testing Normal Remote with TV ---");
        normalRemote.powerOn();
        normalRemote.powerOff();

        System.out.println("\n--- Testing Advanced Remote with TV ---");
        advancedRemoteTV.powerOn();
        advancedRemoteTV.volumeUp();
        advancedRemoteTV.mute();
        advancedRemoteTV.powerOff();

        // 2. Testing Radio (The new device)
        Device radio = new Radio();
        AdvancedRemote advancedRemoteRadio = new AdvancedRemote(radio);

        System.out.println("\n--- Testing Advanced Remote with Radio ---");
        // Notice we are using the SAME AdvancedRemote class, but it now controls a Radio!
        advancedRemoteRadio.powerOn();
        advancedRemoteRadio.volumeUp();
        advancedRemoteRadio.volumeUp();
        advancedRemoteRadio.mute();
        advancedRemoteRadio.powerOff();
    }
}
