package Structural.Bridge.abstraction;

import Structural.Bridge.implementation.Device;

public abstract class Remote {
    protected Device device;

    public Remote(Device device) {
        this.device = device;
    }

    public void powerOn(){
        this.device.powerOn();
    };

    public void powerOff(){
        this.device.powerOff();
    };

}
