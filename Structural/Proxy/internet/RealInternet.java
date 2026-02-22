package Structural.Proxy.internet;

public class RealInternet implements Internet{

    @Override
    public void connectTo(String server){
        System.out.println("Connected to the server: " + server);
    }
}
