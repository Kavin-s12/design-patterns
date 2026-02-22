package Structural.Proxy;

import Structural.Proxy.internet.RealInternet;

public class Main {
    public static void main(String[] args) {
        // 1. Create the Real Object
        RealInternet realInternet = new RealInternet();

        // 2. Wrap it in the Proxy (Dependency Injection)
        ProxyInternet proxyInternet = new ProxyInternet(realInternet);

        System.out.println("--- Accessing Allowed Sites ---");
        proxyInternet.connectTo("google.com");
        proxyInternet.connectTo("openai.com");

        System.out.println("\n--- Accessing Banned Sites ---");
        proxyInternet.connectTo("abc.com");
        proxyInternet.connectTo("def.com");
        proxyInternet.connectTo("ijk.com");
        proxyInternet.connectTo("lnm.com");
        proxyInternet.connectTo("ABC.com"); 
    }
}
