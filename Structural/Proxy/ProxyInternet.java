package Structural.Proxy;

import Structural.Proxy.internet.Internet;

import java.util.ArrayList;
import java.util.List;

public class ProxyInternet implements Internet {

    private final Internet realInternet;
    
    // Static: Shared by ALL users. One change affects everyone immediately.
    private static final List<String> bannedSites = new ArrayList<>();

    static {
        bannedSites.add("abc.com");
        bannedSites.add("def.com");
        bannedSites.add("ijk.com");
        bannedSites.add("lnm.com");
    }

    public ProxyInternet(Internet realInternet) {
        this.realInternet = realInternet;
    }

    // Static method to update the global rules
    public static void addBannedSite(String site) {
        bannedSites.add(site.toLowerCase());
        System.out.println("ADMIN: Banned " + site + " for everyone.");
    }

    @Override
    public void connectTo(String server) {
        if (bannedSites.contains(server.toLowerCase())) {
            System.out.println("Access Denied to " + server);
        } else {
            realInternet.connectTo(server);
        }
    }
}
