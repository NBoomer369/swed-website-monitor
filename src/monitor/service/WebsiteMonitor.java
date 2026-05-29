package monitor.service;
import java.util.ArrayList;
import java.util.List;

public class WebsiteMonitor {
    private List<Observer> observers = new ArrayList<>();
    private List<String> monitoredUrls = new ArrayList<>();

    public void attach(Observer observer) {
        observers.add(observer);
    }

    public void addUrl(String url) {
        monitoredUrls.add(url);
    }

    public void checkWebsites() {
        System.out.println("\n--- Periodically Checking Websites ---");
        for (String url : monitoredUrls) {
            if (detectUpdate(url)) {
                notifyObservers(url);
            }
        }
    }

    private boolean detectUpdate(String url) {

        return Math.random() > 0.5;
    }

    private void notifyObservers(String websiteUrl) {
        for (Observer obs : observers) {
            if (obs instanceof Subscription && ((Subscription) obs).getWebsiteUrl().equals(websiteUrl)) {
                obs.update(websiteUrl);
            }
        }
    }
}

