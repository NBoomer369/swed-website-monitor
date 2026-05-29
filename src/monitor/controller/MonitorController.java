package monitor.controller;
import monitor.model.User;
import monitor.service.Subscription;
import monitor.service.WebsiteMonitor;

public class MonitorController {
    private WebsiteMonitor monitor = new WebsiteMonitor();

    public void createSubscription(String subId, String url, String channel, User user) {
        Subscription sub = new Subscription(subId, url, channel, user);
        monitor.attach(sub);
        monitor.addUrl(url);
    }

    public void startEmulation() {
        monitor.checkWebsites();
    }
}