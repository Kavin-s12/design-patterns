package Structural.Bridge.implementation;

public abstract class BaseDevice implements Device {
    protected boolean powerOn = false;
    protected int volume = 0;
    private final String deviceName;

    public BaseDevice(String deviceName) {
        this.deviceName = deviceName;
    }

    @Override
    public void powerOn() {
        powerOn = true;
        System.out.println(deviceName + " is powered ON");
    }

    @Override
    public void powerOff() {
        powerOn = false;
        System.out.println(deviceName + " is powered OFF");
    }

    @Override
    public void setVolume(int volume) {
        if (powerOn) {
            if (volume >= 0 && volume <= 100) {
                this.volume = volume;
                System.out.println(deviceName + " volume set to " + volume);
            } else {
                System.out.println("Volume is not in range");
            }
        } else {
            System.out.println(deviceName + " is off, cannot set volume.");
        }
    }

    @Override
    public void volumeUp() {
        if (powerOn && volume < 100) {
            volume++;
            System.out.println(deviceName + " volume increased to " + volume);
        } else if (powerOn && volume == 100) {
            System.out.println(deviceName + " volume is already at maximum.");
        } else {
            System.out.println(deviceName + " is off, cannot change volume.");
        }
    }

    @Override
    public void volumeDown() {
        if (powerOn && volume > 0) {
            volume--;
            System.out.println(deviceName + " volume decreased to " + volume);
        } else if (powerOn && volume == 0) {
            System.out.println(deviceName + " volume is already at minimum.");
        } else {
            System.out.println(deviceName + " is off, cannot change volume.");
        }
    }
}
